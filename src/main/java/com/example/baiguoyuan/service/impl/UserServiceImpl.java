package com.example.baiguoyuan.service.impl;

import com.example.baiguoyuan.dto.UserRegisterDTO;
import com.example.baiguoyuan.entity.User;
import com.example.baiguoyuan.mapper.UserMapper;
import com.example.baiguoyuan.service.UserService;
import com.example.baiguoyuan.util.Result;
import jakarta.annotation.Resource;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    @Resource
    private RedisTemplate<String, String> redisTemplate;

    @Resource
    private JavaMailSender mailSender;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    //生成5位大小写+数字验证码
    private String randomCode() {
        String str = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            sb.append(str.charAt(random.nextInt(str.length())));
        }
        return sb.toString();
    }

    //====================原有历史业务方法 全部保留不动====================
    @Override
    public User getUserByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    @Override
    public List<User> getAllUser() {
        return userMapper.selectAll();
    }

    @Override
    public User getUserById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public int addUser(User user) {
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        return userMapper.insert(user);
    }

    @Override
    public int editUser(User user) {
        return userMapper.update(user);
    }

    @Override
    public int delUser(Integer id) {
        return userMapper.deleteById(id);
    }

    @Override
    public int changeStatus(Integer id, Integer status) {
        return userMapper.updateStatus(id, status);
    }

    @Override
    public int register(User user) {
        int count = userMapper.countByUsername(user.getUsername());
        if (count > 0) {
            return -1;
        }
        user.setStatus(1);
        return userMapper.insert(user);
    }

    //====================注册邮箱验证码====================
    @Override
    public void sendCode(String email) {
        String code = randomCode();
        redisTemplate.opsForValue().set("code:" + email, code, 5, TimeUnit.MINUTES);
        try {
            MimeMessage msg = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(msg, true);
            helper.setFrom("xixin5288@qq.com");
            helper.setTo(email);
            helper.setSubject("百果园注册验证码");
            helper.setText("您的验证码：" + code + "，有效期5分钟");
            mailSender.send(msg);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Result<?> register(UserRegisterDTO dto) {
        String redisCode = redisTemplate.opsForValue().get("code:" + dto.getEmail());
        if (redisCode == null || !redisCode.equals(dto.getCode())) {
            return Result.error(5001, "验证码错误");
        }
        User userDb = userMapper.selectByUsername(dto.getUsername());
        if (userDb != null) {
            return Result.error(5002, "账号已注册");
        }
        //前端MD5密码，后端BCrypt加密入库
        String safePwd = encoder.encode(dto.getPassword());
        User saveUser = new User();
        saveUser.setUsername(dto.getUsername());
        saveUser.setPassword(safePwd);
        saveUser.setPhone(dto.getPhone());
        saveUser.setEmail(dto.getEmail());
        saveUser.setStatus(1);
        userMapper.insert(saveUser);
        return Result.success();
    }

    //====================重载1：无验证码旧登录（兼容原有）====================
    @Override
    public Result<?> login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            return Result.error(5001, "账号不存在");
        }
        if (!encoder.matches(password, user.getPassword())) {
            return Result.error(5003, "密码错误");
        }
        Integer status = user.getStatus();
        if (status != null && status == 0) {
            return Result.error(5004, "账号已被禁用，无法登录");
        }
        RequestAttributes ra = RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = ((ServletRequestAttributes) ra).getRequest();
        HttpSession session = request.getSession();
        session.setAttribute("loginUser", user);
        return Result.success("登录成功");
    }

    //====================重载2：带验证码登录====================
    @Override
    public Result<?> login(String username, String password, String inputCode, HttpServletRequest request) {
        //1、验证码校验
        String sessionId = request.getSession().getId();
        String redisCode = redisTemplate.opsForValue().get("loginCode:" + sessionId);
        if (redisCode == null || !redisCode.equalsIgnoreCase(inputCode)) {
            return Result.error("验证码不正确");
        }
        //2、查询用户
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            return Result.error("账号不存在");
        }
        //3、密码校验（BCrypt比对）
        if (!encoder.matches(password, user.getPassword())) {
            return Result.error("账号或密码错误");
        }
        //4、账号禁用校验
        Integer status = user.getStatus();
        if (status != null && status == 0) {
            return Result.error("账号已被禁用，无法登录");
        }
        //5、记录登录IP、登录时间
        String ip = getIpAddr(request);
        user.setLoginIp(ip);
        user.setLoginTime(LocalDateTime.now());
        userMapper.update(user);

        //6、存入Session
        HttpSession session = request.getSession();
        session.setAttribute("loginUser", user);
        //销毁本次验证码
        redisTemplate.delete("loginCode:" + sessionId);
        return Result.success("登录成功");
    }

    //获取客户端真实IP
    private String getIpAddr(HttpServletRequest request) {
        String ip = request.getHeader("x-forwarded-for");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }

    //生成登录页验证码，存入Redis
    @Override
    public String createCode(String sessionId) {
        String code = randomCode();
        redisTemplate.opsForValue().set("loginCode:" + sessionId, code, 5, TimeUnit.MINUTES);
        return code;
    }

    //====================【新增 个人中心三个实现方法】====================
    @Override
    public User getById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public void updateUserInfo(Integer id, String nickname, String phone, String email) {
        userMapper.updateInfo(id, nickname, phone, email);
    }

    @Override
    public Result<String> updatePassword(Integer userId, String oldPwd, String newPwd) {
        //根据id查询数据库用户
        User dbUser = userMapper.selectById(userId);
        //校验原密码 BCrypt
        if (!encoder.matches(oldPwd, dbUser.getPassword())) {
            return Result.error("原密码输入错误");
        }
        //新密码加密
        String newEncodePwd = encoder.encode(newPwd);
        userMapper.updatePwd(userId, newEncodePwd);
        return Result.success("密码修改成功，请重新登录");
    }
}