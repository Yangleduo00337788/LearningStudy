// 声明当前文件所属的包
package com.jd.ecommerce.service.impl;

// 导入 LambdaQueryWrapper：查询条件构建器
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

// 导入 Category 实体类
import com.jd.ecommerce.entity.Category;

// 导入 CategoryMapper：数据访问层接口
import com.jd.ecommerce.mapper.CategoryMapper;

// 导入 CategoryService 接口
import com.jd.ecommerce.service.CategoryService;

// 导入 @Autowired 和 @Service 注解
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// 导入 List 集合
import java.util.List;

/**
 * 商品分类业务逻辑层实现类。
 *
 * <p>实现 {@link CategoryService} 接口，包含分类的增删改查具体业务逻辑。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Service 标记这是一个服务类，Spring 会自动创建实例
@Service

// implements CategoryService 表示实现了 CategoryService 接口
public class CategoryServiceImpl implements CategoryService {

    // @Autowired 自动注入 CategoryMapper
    // Spring 会自动创建 CategoryMapper 的实例并赋值给这个变量
    @Autowired
    private CategoryMapper categoryMapper;

    /**
     * 获取所有分类列表。
     *
     * @return 分类列表
     */
    @Override
    public List<Category> getAllCategories() {
        // selectList(null) 表示查询所有记录，不加任何条件
        // 等价于 SQL：SELECT * FROM category
        return categoryMapper.selectList(null);
    }

    /**
     * 根据分类ID查询分类信息。
     *
     * @param id 分类ID
     * @return 分类信息，不存在时返回 null
     */
    @Override
    public Category getCategoryById(Long id) {
        // selectById() 根据主键查询
        // 等价于 SQL：SELECT * FROM category WHERE id = ?
        return categoryMapper.selectById(id);
    }

    /**
     * 根据父分类ID获取子分类列表。
     *
     * @param parentId 父分类ID
     * @return 子分类列表
     */
    @Override
    public List<Category> getCategoriesByParentId(Long parentId) {
        // 创建查询条件
        LambdaQueryWrapper<Category> wrapper = new LambdaQueryWrapper<>();
        // 设置条件：WHERE parent_id = ?
        wrapper.eq(Category::getParentId, parentId);
        // 查询子分类列表
        return categoryMapper.selectList(wrapper);
    }

    /**
     * 新增商品分类。
     *
     * @param category 分类信息
     * @return 新增后的分类信息（包含自动生成的ID）
     */
    @Override
    public Category createCategory(Category category) {
        // insert() 插入一条记录
        // 等价于 SQL：INSERT INTO category (name, parent_id, level) VALUES (?, ?, ?)
        categoryMapper.insert(category);
        // 返回包含 ID 的对象
        return category;
    }

    /**
     * 修改商品分类。
     *
     * @param category 包含要更新的数据，必须包含 id 字段
     */
    @Override
    public void updateCategory(Category category) {
        // updateById() 根据 ID 更新
        // 等价于 SQL：UPDATE category SET name=?, sort=? WHERE id=?
        categoryMapper.updateById(category);
    }

    /**
     * 删除商品分类（逻辑删除，将 deleted 字段设为 1）。
     *
     * @param id 分类ID
     */
    @Override
    public void deleteCategory(Long id) {
        // deleteById() 执行逻辑删除
        // 等价于 SQL：UPDATE category SET deleted=1 WHERE id=?
        // 数据不会真正删除，只是标记为已删除
        categoryMapper.deleteById(id);
    }
}
