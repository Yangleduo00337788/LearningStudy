// 声明当前文件所属的包
// service.impl 包存放 Service 接口的具体实现类
package com.jd.ecommerce.service.impl;

// 导入 LambdaQueryWrapper：MyBatis-Plus 提供的查询条件构建器
// 用于构建 SQL 的 WHERE 条件，如 WHERE username = ?
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

// 导入 User 实体类
import com.jd.ecommerce.entity.User;

// 导入 UserMapper：数据访问层接口
import com.jd.ecommerce.mapper.UserMapper;

// 导入 UserService 接口：本类要实现这个接口
import com.jd.ecommerce.service.UserService;

// 导入 @Autowired 注解：Spring 的自动注入
import org.springframework.beans.factory.annotation.Autowired;

// 导入 @Service 注解：标记这是一个服务类
import org.springframework.stereotype.Service;

/**
 * 用户业务逻辑层实现类。
 *
 * <p>实现 {@link UserService} 接口，包含用户注册、登录、查询、更新的具体业务逻辑。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Service 告诉 Spring："这是一个服务类，请帮我创建实例并管理"
// Spring 会自动创建 UserServiceImpl 的实例（称为 Bean）
// 其他类就可以通过 @Autowired 注入这个实例来使用
@Service

// implements UserService 表示这个类实现了 UserService 接口
// 必须实现接口中定义的所有方法
public class UserServiceImpl implements UserService {

    // @Autowired 告诉 Spring："请帮我注入 UserMapper 的实例"
    // Spring 会自动找到 UserMapper 的实例并赋值给这个变量
    // 你不需要手动创建：UserMapper userMapper = new UserMapperImpl();
    // Spring 帮你搞定一切，这叫"控制反转"（IoC）
    @Autowired
    private UserMapper userMapper;

    /**
     * 用户注册。
     *
     * <p>业务流程：
     * <ol>
     *     <li>检查用户名是否已存在</li>
     *     <li>创建新用户对象</li>
     *     <li>保存到数据库</li>
     *     <li>返回用户信息</li>
     * </ol></p>
     *
     * @param username 用户名
     * @param password 密码
     * @return 注册成功后的用户信息
     * @throws RuntimeException 当用户名已存在时
     */
    // @Override 表示这个方法是实现接口中的方法
    // 如果接口中没有这个方法，编译会报错
    @Override
    public User register(String username, String password) {

        // 第一步：检查用户名是否已存在
        // 创建查询条件构建器
        // LambdaQueryWrapper 是 MyBatis-Plus 提供的工具，用于构建 SQL 的 WHERE 条件
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();

        // 设置查询条件：WHERE username = ?
        // User::getUsername 是 Java 8 的方法引用，等价于 user -> user.getUsername()
        // .eq() 表示 "equals"（等于）
        // 最终生成的 SQL：SELECT * FROM user WHERE username = ? LIMIT 1
        wrapper.eq(User::getUsername, username);

        // 执行查询，返回一条记录
        // selectOne() 表示查询一条记录
        // 如果没有找到匹配的记录，返回 null
        User existUser = userMapper.selectOne(wrapper);

        // 检查用户名是否已存在
        // 如果 existUser 不为 null，说明数据库中已经有这个用户名了
        if (existUser != null) {
            // 抛出运行时异常，前端会收到错误信息
            throw new RuntimeException("用户名已存在，请登录");
        }

        // 第二步：创建新用户对象
        User user = new User();

        // 设置用户名
        user.setUsername(username);

        // 设置密码（暂时使用明文，生产环境应加密）
        user.setPassword(password);

        // 设置用户状态为正常（1 表示正常，0 表示禁用）
        user.setStatus(1);

        // 第三步：保存到数据库
        // insert() 方法会自动执行 INSERT 语句
        // 等价于 SQL：INSERT INTO user (username, password, status) VALUES (?, ?, ?)
        // 执行后，数据库会自动生成 id 并回填到 user 对象中
        userMapper.insert(user);

        // 第四步：返回用户信息（包含自动生成的 ID）
        return user;
    }

    /**
     * 用户登录。
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录成功后的用户信息
     * @throws RuntimeException 当用户不存在、密码错误或账号被禁用时
     */
    @Override
    public User login(String username, String password) {

        // 第一步：根据用户名查询用户
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        User user = userMapper.selectOne(wrapper);

        // 第二步：检查用户是否存在
        // 如果 user 为 null，说明数据库中没有这个用户名
        if (user == null) {
            throw new RuntimeException("用户不存在，请注册");
        }

        // 第三步：检查密码是否正确
        // equals() 方法比较两个字符串是否相等
        // ! 表示取反，即"密码不等于"时抛出异常
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("密码错误，请重试");
        }

        // 第四步：检查账号状态
        // status == 0 表示账号被禁用
        if (user.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }

        // 第五步：登录成功，返回用户信息
        return user;
    }

    /**
     * 根据用户ID查询用户信息。
     *
     * @param id 用户ID
     * @return 用户信息，不存在时返回 null
     */
    @Override
    public User getUserById(Long id) {
        // selectById() 是 MyBatis-Plus 提供的方法
        // 等价于 SQL：SELECT * FROM user WHERE id = ?
        return userMapper.selectById(id);
    }

    /**
     * 更新用户信息。
     *
     * @param user 包含要更新的数据，必须包含 id 字段
     */
    @Override
    public void updateUser(User user) {
        // updateById() 是 MyBatis-Plus 提供的方法
        // 等价于 SQL：UPDATE user SET username=?, nickname=?, ... WHERE id=?
        // 只会更新 user 对象中不为 null 的字段
        userMapper.updateById(user);
    }
}
