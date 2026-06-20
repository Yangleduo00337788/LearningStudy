// 声明当前文件所属的包
// controller 包存放控制器类，负责接收 HTTP 请求并返回响应
package com.jd.ecommerce.controller;

// 导入 User 实体类
import com.jd.ecommerce.entity.User;

// 导入 UserService：业务逻辑层接口
import com.jd.ecommerce.service.UserService;

// 导入 Result：统一返回结果类
import com.jd.ecommerce.util.Result;

// 导入 @Autowired：Spring 的自动注入注解
import org.springframework.beans.factory.annotation.Autowired;

// 导入 Web 相关注解：
// - @RestController：标记这是一个控制器，返回 JSON 数据
// - @RequestMapping：设置 URL 路径前缀
// - @PostMapping：处理 POST 请求
// - @GetMapping：处理 GET 请求
// - @PutMapping：处理 PUT 请求
// - @RequestBody：从请求体获取 JSON 数据
// - @PathVariable：从 URL 路径获取参数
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
// @RestController = @Controller + @ResponseBody
// @Controller：告诉 Spring "这是一个控制器"
// @ResponseBody：告诉 Spring "返回值直接作为 JSON 响应，不要跳转页面"
// 合在一起 = "这是一个返回 JSON 数据的控制器"
@RestController

// @RequestMapping("/api/user") 设置这个控制器的 URL 前缀
// 所有方法的路径都会加上 /api/user
// 例如：register 方法的完整路径是 /api/user/register
@RequestMapping("/api/user")

// 类定义：UserController 处理用户相关的请求
public class UserController {

    // @Autowired 自动注入 UserService
    // Spring 会自动创建 UserService 的实例并赋值给这个变量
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
    // @PostMapping("/register") 处理 POST 请求
    // POST 通常用于"创建"操作（如注册新用户）
    // 完整路径：POST http://localhost:8080/api/user/register
    @PostMapping("/register")

    // @RequestBody 表示从请求体中获取 JSON 数据
    // Spring 会自动将 JSON 转换成 User 对象
    // 例如：{"username":"zhangsan","password":"123456"}
    // 会自动转成：User 对象，username="zhangsan"，password="123456"
    public Result<User> register(@RequestBody User user) {
        try {
            // 调用 Service 的注册方法
            User registeredUser = userService.register(user.getUsername(), user.getPassword());
            // 返回成功结果，包装成统一格式
            return Result.success(registeredUser);
        } catch (RuntimeException e) {
            // 捕获异常，返回失败结果
            // e.getMessage() 获取异常信息，如"用户名已存在"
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
    // @PostMapping("/login") 处理 POST 请求
    // 登录用 POST 而不是 GET，因为 GET 的参数会显示在 URL 中（不安全）
    @PostMapping("/login")
    public Result<String> login(@RequestBody User user) {
        try {
            // 调用 Service 的登录方法
            userService.login(user.getUsername(), user.getPassword());
            // 返回成功结果
            return Result.success("登录成功");
        } catch (RuntimeException e) {
            // 捕获异常，返回失败结果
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
    // @GetMapping("/{id}") 处理 GET 请求
    // {id} 是路径参数，会被替换为实际的值
    // 例如：访问 /api/user/123，id 就是 123
    @GetMapping("/{id}")

    // @PathVariable 表示从 URL 路径中提取参数
    // /api/user/123 中的 123 会自动转成 Long 类型的 id
    public Result<User> getUserById(@PathVariable Long id) {
        // 调用 Service 根据 ID 查询用户
        User user = userService.getUserById(id);

        // 判断用户是否存在
        if (user == null) {
            return Result.error("用户不存在");
        }

        // 安全考虑：清空密码字段，不返回给前端
        // 密码是敏感信息，不应该暴露给客户端
        user.setPassword(null);

        // 返回成功结果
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
    // @PutMapping("/{id}") 处理 PUT 请求
    // PUT 通常用于"修改"操作
    @PutMapping("/{id}")
    public Result<Void> updateUser(@PathVariable Long id, @RequestBody User user) {
        // 将 URL 中的 ID 设置到 user 对象中
        // 因为前端发送的 JSON 中可能没有 id 字段
        user.setId(id);

        // 安全考虑：不允许通过此接口修改密码
        // 密码修改应该有专门的接口
        user.setPassword(null);

        // 调用 Service 更新用户
        userService.updateUser(user);

        // 返回成功结果（不带数据）
        return Result.success();
    }
}
