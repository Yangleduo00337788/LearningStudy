package com.jd.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jd.ecommerce.entity.User;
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
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
