// 声明当前文件所属的包
package com.jd.ecommerce.controller;

// 导入 Category 实体类
import com.jd.ecommerce.entity.Category;

// 导入 CategoryService：业务逻辑层接口
import com.jd.ecommerce.service.CategoryService;

// 导入 Result：统一返回结果类
import com.jd.ecommerce.util.Result;

// 导入 @Autowired 和 Web 相关注解
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// 导入 List 集合
import java.util.List;

/**
 * 商品分类控制器。
 *
 * <p>处理所有与商品分类相关的 HTTP 请求，包括查询、新增、修改、删除。</p>
 *
 * <p>接口列表：
 * <table border="1">
 *     <tr><th>方法</th><th>URL</th><th>说明</th></tr>
 *     <tr><td>GET</td><td>/api/category</td><td>获取所有分类</td></tr>
 *     <tr><td>GET</td><td>/api/category/{id}</td><td>根据ID获取分类</td></tr>
 *     <tr><td>GET</td><td>/api/category/parent/{parentId}</td><td>获取子分类</td></tr>
 *     <tr><td>POST</td><td>/api/category</td><td>新增分类</td></tr>
 *     <tr><td>PUT</td><td>/api/category/{id}</td><td>修改分类</td></tr>
 *     <tr><td>DELETE</td><td>/api/category/{id}</td><td>删除分类</td></tr>
 * </table></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @RestController 返回 JSON 数据的控制器
@RestController
// @RequestMapping("/api/category") 设置 URL 前缀
@RequestMapping("/api/category")
public class CategoryController {

    // @Autowired 自动注入 CategoryService
    @Autowired
    private CategoryService categoryService;

    /**
     * 获取所有分类列表。
     *
     * @return 分类列表
     */
    // @GetMapping 处理 GET 请求，路径：/api/category
    @GetMapping
    public Result<List<Category>> getAllCategories() {
        // 调用 Service 查询所有分类
        List<Category> categories = categoryService.getAllCategories();
        // 包装成统一格式返回
        return Result.success(categories);
    }

    /**
     * 根据分类ID查询分类信息。
     *
     * @param id 分类ID
     * @return 分类信息
     */
    // @GetMapping("/{id}") 处理 GET 请求，路径：/api/category/1
    @GetMapping("/{id}")
    public Result<Category> getCategoryById(@PathVariable Long id) {
        // 调用 Service 根据 ID 查询
        Category category = categoryService.getCategoryById(id);

        // 判断是否找到
        if (category == null) {
            return Result.error("商品分类不存在");
        }

        // 返回成功结果
        return Result.success(category);
    }

    /**
     * 根据父分类ID获取子分类列表。
     *
     * <p>示例：/api/category/parent/1 获取"电子产品"的所有子分类。</p>
     *
     * @param parentId 父分类ID
     * @return 子分类列表
     */
    // @GetMapping("/parent/{parentId}") 处理 GET 请求
    // 路径：/api/category/parent/1
    // 为什么用 /parent/{parentId} 而不是 /{parentId}？
    // 因为要避免与上面的 /{id} 冲突
    @GetMapping("/parent/{parentId}")
    public Result<List<Category>> getCategoriesByParentId(@PathVariable Long parentId) {
        // 调用 Service 查询子分类
        List<Category> categories = categoryService.getCategoriesByParentId(parentId);
        // 返回子分类列表
        return Result.success(categories);
    }

    /**
     * 新增商品分类。
     *
     * @param category 分类信息
     * @return 新增后的分类信息
     */
    // @PostMapping 处理 POST 请求，路径：/api/category
    @PostMapping
    public Result<Category> createCategory(@RequestBody Category category) {
        // @RequestBody 从请求体获取 JSON 数据并转成 Category 对象
        // 调用 Service 创建分类
        Category created = categoryService.createCategory(category);
        // 返回创建后的分类（包含自动生成的 ID）
        return Result.success(created);
    }

    /**
     * 修改商品分类。
     *
     * @param id       分类ID
     * @param category 要更新的分类信息
     * @return 更新结果
     */
    // @PutMapping("/{id}") 处理 PUT 请求，路径：/api/category/1
    @PutMapping("/{id}")
    public Result<Void> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        // 将 URL 中的 ID 设置到对象中
        // Category 的 id 是 Integer 类型，需要转换
        category.setId(Math.toIntExact(id));
        // 调用 Service 修改分类
        categoryService.updateCategory(category);
        // 返回成功结果
        return Result.success();
    }

    /**
     * 删除商品分类（逻辑删除）。
     *
     * @param id 分类ID
     * @return 删除结果
     */
    // @DeleteMapping("/{id}") 处理 DELETE 请求，路径：/api/category/1
    @DeleteMapping("/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        // 调用 Service 删除分类（逻辑删除）
        categoryService.deleteCategory(id);
        // 返回成功结果
        return Result.success();
    }
}
