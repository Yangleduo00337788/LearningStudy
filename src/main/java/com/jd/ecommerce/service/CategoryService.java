package com.jd.ecommerce.service;

import com.jd.ecommerce.entity.Category;

import java.util.List;

/**
 * 商品分类业务逻辑层接口。
 *
 * <p>定义商品分类相关的业务方法，具体实现在 {@link com.jd.ecommerce.service.impl.CategoryServiceImpl} 中。</p>
 *
 * <p>职责说明：
 * <ul>
 *     <li>分类查询：获取所有分类、根据ID查询、根据父ID查询子分类</li>
 *     <li>分类管理：新增、修改、删除分类</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
public interface CategoryService {

    /**
     * 获取所有分类列表。
     *
     * @return 分类列表
     */
    List<Category> getAllCategories();

    /**
     * 根据分类ID查询分类信息。
     *
     * @param id 分类ID
     * @return 分类信息，不存在时返回 null
     */
    Category getCategoryById(Long id);

    /**
     * 根据父分类ID获取子分类列表。
     *
     * <p>示例：传入 parentId=1（电子产品），返回手机、电脑等子分类。</p>
     *
     * @param parentId 父分类ID
     * @return 子分类列表
     */
    List<Category> getCategoriesByParentId(Long parentId);

    /**
     * 新增商品分类。
     *
     * @param category 分类信息
     * @return 新增后的分类信息（包含自动生成的ID）
     */
    Category createCategory(Category category);

    /**
     * 修改商品分类。
     *
     * @param category 包含要更新的数据，必须包含 id 字段
     */
    void updateCategory(Category category);

    /**
     * 删除商品分类（逻辑删除）。
     *
     * @param id 分类ID
     */
    void deleteCategory(Long id);
}
