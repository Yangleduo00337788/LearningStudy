package com.jd.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jd.ecommerce.entity.Category;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品分类数据访问层接口。
 *
 * <p>继承 BaseMapper，自动获得 MyBatis-Plus 提供的基本 CRUD 操作方法。</p>
 *
 * <p>常用方法：
 * <ul>
 *     <li>insert(Category category) - 新增分类</li>
 *     <li>deleteById(Integer id) - 根据ID删除分类</li>
 *     <li>updateById(Category category) - 根据ID更新分类</li>
 *     <li>selectById(Integer id) - 根据ID查询分类</li>
 *     <li>selectList(Wrapper wrapper) - 查询分类列表</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
}
