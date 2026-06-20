package com.jd.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jd.ecommerce.entity.User;
import com.jd.ecommerce.mapper.UserMapper;
import com.jd.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户业务逻辑层实现类。
 *
 * <p>实现 {@link UserService} 接口，包含用户注册、登录、查询、更新的具体业务逻辑。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@Service
public class UserServiceImpl implements UserService {

    /**
     * 用户数据访问对象，由 Spring 自动注入。
     * 通过 @Autowired 注解实现依赖注入，无需手动创建实例。
     */
    @Autowired
    private UserMapper userMapper;

    /**
     * 用户注册。
     *
     * <p>业务流程：
     * <ol>
     *     <li>检查用户名是否已存在</li>
     *     <li>创建新用户对象，设置初始状态为正常</li>
     *     <li>保存到数据库</li>
     *     <li>返回包含ID的用户对象</li>
     * </ol></p>
     *
     * @param username 用户名
     * @param password 密码（暂存明文，生产环境应加密）
     * @return 注册成功后的用户信息
     * @throws RuntimeException 当用户名已存在时
     */
    @Override
    public User register(String username, String password) {
        // 第一步：检查用户名是否已存在
        // 创建查询条件：WHERE username = ?
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        User existUser = userMapper.selectOne(wrapper);

        if (existUser != null) {
            throw new RuntimeException("用户名已存在，请登录");
        }

        // 第二步：创建新用户对象
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        // 设置用户状态为正常
        user.setStatus(1);

        // 第三步：保存到数据库
        // insert() 执行后，数据库会自动生成 id 并回填到对象中
        userMapper.insert(user);

        // 第四步：返回用户信息
        return user;
    }

    /**
     * 用户登录。
     *
     * <p>业务流程：
     * <ol>
     *     <li>根据用户名查询用户</li>
     *     <li>验证密码是否正确</li>
     *     <li>检查账号状态是否正常</li>
     *     <li>返回用户信息</li>
     * </ol></p>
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
        if (user == null) {
            throw new RuntimeException("用户不存在，请注册");
        }

        // 第三步：检查密码是否正确
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("密码错误，请重试");
        }

        // 第四步：检查账号状态
        if (user.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }

        // 第五步：返回用户信息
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
        return userMapper.selectById(id);
    }

    /**
     * 更新用户信息。
     *
     * @param user 包含要更新的数据，必须包含 id 字段
     */
    @Override
    public void updateUser(User user) {
        userMapper.updateById(user);
    }
}
