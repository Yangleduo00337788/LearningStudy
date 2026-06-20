package com.jd.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jd.ecommerce.entity.Category;
import com.jd.ecommerce.mapper.CategoryMapper;
import com.jd.ecommerce.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商品分类业务逻辑层实现类。
 *
 * <p>实现 {@link CategoryService} 接口，包含分类的增删改查具体业务逻辑。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    /**
     * 分类数据访问对象，由 Spring 自动注入。
     */
    @Autowired
    private CategoryMapper categoryMapper;

    /**
     * 获取所有分类列表。
     *
     * @return 分类列表
     */
    @Override
    public List<Category> getAllCategories() {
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
        return categoryMapper.selectById(id);
    }

    /**
     * 根据父分类ID获取子分类列表。
     *
     * <p>示例：传入 parentId=1（电子产品），返回手机、电脑等子分类。</p>
     *
     * @param parentId 父分类ID
     * @return 子分类列表
     */
    @Override
    public List<Category> getCategoriesByParentId(Long parentId) {
        LambdaQueryWrapper<Category> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Category::getParentId, parentId);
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
        categoryMapper.insert(category);
        return category;
    }

    /**
     * 修改商品分类。
     *
     * @param category 包含要更新的数据，必须包含 id 字段
     */
    @Override
    public void updateCategory(Category category) {
        categoryMapper.updateById(category);
    }

    /**
     * 删除商品分类（逻辑删除，将 deleted 字段设为 1）。
     *
     * @param id 分类ID
     */
    @Override
    public void deleteCategory(Long id) {
        categoryMapper.deleteById(id);
    }
}
