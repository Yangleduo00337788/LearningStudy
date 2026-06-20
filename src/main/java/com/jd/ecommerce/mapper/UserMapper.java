// 声明当前文件所属的包
// mapper 包存放数据访问层接口，负责与数据库交互
package com.jd.ecommerce.mapper;

// 导入 BaseMapper：MyBatis-Plus 提供的基础 Mapper 接口
// 继承它就能自动获得所有 CRUD（增删改查）方法
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

// 导入 User 实体类：指定这个 Mapper 操作的是哪张表
import com.jd.ecommerce.entity.User;

// 导入 Mapper 注解：告诉 Spring 这是一个数据访问接口
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户数据访问层接口。
 *
 * <p>继承 BaseMapper，自动获得 MyBatis-Plus 提供的基本 CRUD 操作方法。</p>
 *
 * <p>已提供的方法：
 * <ul>
 *     <li>insert(User user) - 新增用户</li>
 *     <li>deleteById(Long id) - 根据ID删除用户</li>
 *     <li>updateById(User user) - 根据ID更新用户</li>
 *     <li>selectById(Long id) - 根据ID查询用户</li>
 *     <li>selectList(Wrapper wrapper) - 查询用户列表</li>
 *     <li>selectOne(Wrapper wrapper) - 查询单条记录</li>
 *     <li>selectCount(Wrapper wrapper) - 查询记录数</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Mapper 注解告诉 Spring："这是一个数据访问接口，请帮我创建实例"
// 没有这个注解，Spring 找不到这个 Bean，会报错
// 另一种方式：在主启动类加 @MapperScan("com.jd.ecommerce.mapper")
@Mapper
// extends BaseMapper<User> 表示继承基础 CRUD 操作
// 泛型 <User> 指定这个 Mapper 操作的是 User 表
// 继承后，你不需要写任何代码，所有基本操作都自动获得
public interface UserMapper extends BaseMapper<User> {
    // 你不需要写任何代码！BaseMapper 已经帮你实现了：
    // - insert(User user)       新增一条用户记录
    // - deleteById(Long id)     根据ID删除用户
    // - updateById(User user)   根据ID更新用户信息
    // - selectById(Long id)     根据ID查询用户
    // - selectList(wrapper)     根据条件查询用户列表
    // - selectOne(wrapper)      根据条件查询单条记录
    // - selectCount(wrapper)    根据条件查询记录总数
    // 如果需要自定义查询，可以在这里添加方法并编写 XML 映射文件
}
