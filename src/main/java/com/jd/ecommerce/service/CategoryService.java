// 声明当前文件所属的包
package com.jd.ecommerce.service;

// 导入 Category 实体类
import com.jd.ecommerce.entity.Category;

// 导入 List 集合：用于存储多个对象
import java.util.List;

/**
 * 商品分类业务逻辑层接口。
 *
 * <p>定义商品分类相关的业务方法，具体实现在 {@link com.jd.ecommerce.service.impl.CategoryServiceImpl} 中。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// 接口定义了分类相关的所有操作
public interface CategoryService {

    /**
     * 获取所有分类列表。
     *
     * @return 分类列表
     */
    // 返回 List<Category>：一个分类对象的列表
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
