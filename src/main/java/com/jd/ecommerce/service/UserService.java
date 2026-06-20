// 声明当前文件所属的包
// service 包存放业务逻辑层接口，定义"能做什么"
package com.jd.ecommerce.service;

// 导入 User 实体类
import com.jd.ecommerce.entity.User;

/**
 * 用户业务逻辑层接口。
 *
 * <p>定义用户相关的业务方法，具体实现在 {@link com.jd.ecommerce.service.impl.UserServiceImpl} 中。
 * 接口只定义"做什么"，实现类定义"怎么做"。</p>
 *
 * <p>职责说明：
 * <ul>
 *     <li>用户注册：校验用户名唯一性，创建新用户</li>
 *     <li>用户登录：验证用户名和密码</li>
 *     <li>用户查询：根据ID查询用户信息</li>
 *     <li>用户更新：修改用户基本信息</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// 这是一个接口（interface），不是类（class）
// 接口定义了方法的签名（方法名、参数、返回值），但不包含具体实现
// 具体实现在 UserServiceImpl 类中
public interface UserService {

    /**
     * 用户注册。
     *
     * <p>业务逻辑：
     * <ol>
     *     <li>检查用户名是否已存在</li>
     *     <li>创建新用户对象</li>
     *     <li>保存到数据库</li>
     *     <li>返回用户信息</li>
     * </ol></p>
     *
     * @param username 用户名，不可为空
     * @param password 密码，不可为空
     * @return 注册成功后的用户信息（包含自动生成的ID）
     * @throws RuntimeException 当用户名已存在时
     */
    // 方法签名：返回类型 方法名(参数类型 参数名)
    // User 表示返回一个 User 对象
    User register(String username, String password);

    /**
     * 用户登录。
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录成功后的用户信息
     * @throws RuntimeException 当用户不存在、密码错误或账号被禁用时
     */
    User login(String username, String password);

    /**
     * 根据用户ID查询用户信息。
     *
     * @param id 用户ID
     * @return 用户信息，不存在时返回 null
     */
    User getUserById(Long id);

    /**
     * 更新用户信息。
     *
     * @param user 包含要更新的数据，必须包含 id 字段
     */
    // void 表示没有返回值
    void updateUser(User user);
}
