package com.jd.ecommerce.controller;

import com.jd.ecommerce.entity.Category;
import com.jd.ecommerce.service.CategoryService;
import com.jd.ecommerce.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
@RestController
@RequestMapping("/api/category")
public class CategoryController {

    /**
     * 分类业务逻辑对象，由 Spring 自动注入。
     */
    @Autowired
    private CategoryService categoryService;

    /**
     * 获取所有分类列表。
     *
     * @return 分类列表
     */
    @GetMapping
    public Result<List<Category>> getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        return Result.success(categories);
    }

    /**
     * 根据分类ID查询分类信息。
     *
     * @param id 分类ID
     * @return 分类信息
     */
    @GetMapping("/{id}")
    public Result<Category> getCategoryById(@PathVariable Long id) {
        Category category = categoryService.getCategoryById(id);
        if (category == null) {
            return Result.error("商品分类不存在");
        }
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
    @GetMapping("/parent/{parentId}")
    public Result<List<Category>> getCategoriesByParentId(@PathVariable Long parentId) {
        List<Category> categories = categoryService.getCategoriesByParentId(parentId);
        return Result.success(categories);
    }

    /**
     * 新增商品分类。
     *
     * @param category 分类信息
     * @return 新增后的分类信息
     */
    @PostMapping
    public Result<Category> createCategory(@RequestBody Category category) {
        Category created = categoryService.createCategory(category);
        return Result.success(created);
    }

    /**
     * 修改商品分类。
     *
     * @param id       分类ID
     * @param category 要更新的分类信息
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        category.setId(Math.toIntExact(id));
        categoryService.updateCategory(category);
        return Result.success();
    }

    /**
     * 删除商品分类（逻辑删除）。
     *
     * @param id 分类ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return Result.success();
    }
}
