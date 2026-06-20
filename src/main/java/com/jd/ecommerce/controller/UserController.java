package com.jd.ecommerce.controller;

import com.jd.ecommerce.entity.User;
import com.jd.ecommerce.service.UserService;
import com.jd.ecommerce.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器。
 *
 * <p>处理所有与用户相关的 HTTP 请求，包括注册、登录、查询、修改。</p>
 *
 * <p>接口列表：
 * <table border="1">
 *     <tr><th>方法</th><th>URL</th><th>说明</th></tr>
 *     <tr><td>POST</td><td>/api/user/register</td><td>用户注册</td></tr>
 *     <tr><td>POST</td><td>/api/user/login</td><td>用户登录</td></tr>
 *     <tr><td>GET</td><td>/api/user/{id}</td><td>查询用户</td></tr>
 *     <tr><td>PUT</td><td>/api/user/{id}</td><td>修改用户</td></tr>
 * </table></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    /**
     * 用户业务逻辑对象，由 Spring 自动注入。
     */
    @Autowired
    private UserService userService;

    /**
     * 用户注册接口。
     *
     * <p>请求示例：
     * <pre>
     * POST http://localhost:8080/api/user/register
     * Content-Type: application/json
     *
     * {"username": "zhangsan", "password": "123456"}
     * </pre></p>
     *
     * @param user 用户信息（从请求体 JSON 中解析）
     * @return 注册结果，包含新用户信息
     */
    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        try {
            User registeredUser = userService.register(user.getUsername(), user.getPassword());
            return Result.success(registeredUser);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 用户登录接口。
     *
     * <p>请求示例：
     * <pre>
     * POST http://localhost:8080/api/user/login
     * Content-Type: application/json
     *
     * {"username": "zhangsan", "password": "123456"}
     * </pre></p>
     *
     * @param user 登录信息（从请求体 JSON 中解析）
     * @return 登录结果
     */
    @PostMapping("/login")
    public Result<String> login(@RequestBody User user) {
        try {
            userService.login(user.getUsername(), user.getPassword());
            return Result.success("登录成功");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 根据ID查询用户信息。
     *
     * <p>请求示例：
     * <pre>
     * GET http://localhost:8080/api/user/1
     * </pre></p>
     *
     * @param id 用户ID（从 URL 路径中提取）
     * @return 用户信息（密码字段已清空）
     */
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        // 安全考虑：清空密码字段，不返回给前端
        user.setPassword(null);
        return Result.success(user);
    }

    /**
     * 修改用户信息。
     *
     * <p>请求示例：
     * <pre>
     * PUT http://localhost:8080/api/user/1
     * Content-Type: application/json
     *
     * {"nickname": "张三", "email": "zhangsan@example.com"}
     * </pre></p>
     *
     * @param id   用户ID（从 URL 路径中提取）
     * @param user 要更新的数据（从请求体 JSON 中解析）
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> updateUser(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        // 安全考虑：不允许通过此接口修改密码
        user.setPassword(null);
        userService.updateUser(user);
        return Result.success();
    }
}
