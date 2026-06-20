package com.jd.ecommerce.controller;

import com.jd.ecommerce.entity.Product;
import com.jd.ecommerce.service.ProductService;
import com.jd.ecommerce.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品控制器。
 *
 * <p>处理所有与商品相关的 HTTP 请求，包括查询、新增、修改、删除、上下架。</p>
 *
 * <p>接口列表：
 * <table border="1">
 *     <tr><th>方法</th><th>URL</th><th>说明</th></tr>
 *     <tr><td>GET</td><td>/api/product</td><td>获取所有商品</td></tr>
 *     <tr><td>GET</td><td>/api/product/{id}</td><td>获取商品详情</td></tr>
 *     <tr><td>GET</td><td>/api/product/category/{categoryId}</td><td>按分类获取商品</td></tr>
 *     <tr><td>POST</td><td>/api/product</td><td>新增商品</td></tr>
 *     <tr><td>PUT</td><td>/api/product/{id}</td><td>修改商品</td></tr>
 *     <tr><td>DELETE</td><td>/api/product/{id}</td><td>删除商品</td></tr>
 *     <tr><td>PUT</td><td>/api/product/{id}/onSale</td><td>商品上架</td></tr>
 *     <tr><td>PUT</td><td>/api/product/{id}/offSale</td><td>商品下架</td></tr>
 * </table></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/product")
public class ProductController {

    /**
     * 商品业务逻辑对象，由 Spring 自动注入。
     */
    @Autowired
    private ProductService productService;

    /**
     * 获取所有商品列表。
     *
     * @return 商品列表
     */
    @GetMapping
    public Result<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return Result.success(products);
    }

    /**
     * 根据商品ID获取商品详情。
     *
     * @param id 商品ID
     * @return 商品详情
     */
    @GetMapping("/{id}")
    public Result<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return Result.error("商品不存在");
        }
        return Result.success(product);
    }

    /**
     * 根据分类ID获取该分类下的商品列表。
     *
     * <p>示例：/api/product/category/4 获取"华为"分类下的所有商品。</p>
     *
     * @param categoryId 分类ID
     * @return 商品列表
     */
    @GetMapping("/category/{categoryId}")
    public Result<List<Product>> getProductsByCategoryId(@PathVariable Long categoryId) {
        List<Product> products = productService.getProductsByCategoryId(categoryId);
        return Result.success(products);
    }

    /**
     * 新增商品。
     *
     * @param product 商品信息
     * @return 新增后的商品信息
     */
    @PostMapping
    public Result<Product> createProduct(@RequestBody Product product) {
        Product created = productService.createProduct(product);
        return Result.success(created);
    }

    /**
     * 修改商品信息。
     *
     * @param id      商品ID
     * @param product 要更新的商品信息
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public Result<Void> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        productService.updateProduct(product);
        return Result.success();
    }

    /**
     * 删除商品（逻辑删除）。
     *
     * @param id 商品ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return Result.success();
    }

    /**
     * 商品上架。
     *
     * <p>将商品状态从"下架"(0)改为"上架"(1)，用户即可在前台看到该商品。</p>
     *
     * @param id 商品ID
     * @return 操作结果
     */
    @PutMapping("/{id}/onSale")
    public Result<Void> onSale(@PathVariable Long id) {
        productService.onSale(id);
        return Result.success();
    }

    /**
     * 商品下架。
     *
     * <p>将商品状态从"上架"(1)改为"下架"(0)，用户将无法看到该商品。</p>
     *
     * @param id 商品ID
     * @return 操作结果
     */
    @PutMapping("/{id}/offSale")
    public Result<Void> offSale(@PathVariable Long id) {
        productService.offSale(id);
        return Result.success();
    }
}
