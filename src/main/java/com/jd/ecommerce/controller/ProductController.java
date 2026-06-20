// 声明当前文件所属的包
package com.jd.ecommerce.controller;

// 导入 Product 实体类
import com.jd.ecommerce.entity.Product;

// 导入 ProductService：业务逻辑层接口
import com.jd.ecommerce.service.ProductService;

// 导入 Result：统一返回结果类
import com.jd.ecommerce.util.Result;

// 导入 @Autowired 和 Web 相关注解
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// 导入 List 集合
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
// @RestController 返回 JSON 数据的控制器
@RestController
// @RequestMapping("/api/product") 设置 URL 前缀
@RequestMapping("/api/product")
public class ProductController {

    // @Autowired 自动注入 ProductService
    @Autowired
    private ProductService productService;

    /**
     * 获取所有商品列表。
     *
     * @return 商品列表
     */
    // @GetMapping 处理 GET 请求，路径：/api/product
    @GetMapping
    public Result<List<Product>> getAllProducts() {
        // 调用 Service 查询所有商品
        List<Product> products = productService.getAllProducts();
        // 返回商品列表
        return Result.success(products);
    }

    /**
     * 根据商品ID获取商品详情。
     *
     * @param id 商品ID
     * @return 商品详情
     */
    // @GetMapping("/{id}") 处理 GET 请求，路径：/api/product/1
    @GetMapping("/{id}")
    public Result<Product> getProductById(@PathVariable Long id) {
        // 调用 Service 根据 ID 查询
        Product product = productService.getProductById(id);

        // 判断是否找到
        if (product == null) {
            return Result.error("商品不存在");
        }

        // 返回商品详情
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
    // @GetMapping("/category/{categoryId}") 处理 GET 请求
    // 路径：/api/product/category/4
    // 为什么用 /category/{categoryId}？
    // 因为要避免与上面的 /{id} 冲突
    @GetMapping("/category/{categoryId}")
    public Result<List<Product>> getProductsByCategoryId(@PathVariable Long categoryId) {
        // 调用 Service 按分类查询
        List<Product> products = productService.getProductsByCategoryId(categoryId);
        // 返回商品列表
        return Result.success(products);
    }

    /**
     * 新增商品。
     *
     * @param product 商品信息
     * @return 新增后的商品信息
     */
    // @PostMapping 处理 POST 请求，路径：/api/product
    @PostMapping
    public Result<Product> createProduct(@RequestBody Product product) {
        // @RequestBody 从请求体获取 JSON 数据并转成 Product 对象
        // 调用 Service 创建商品
        Product created = productService.createProduct(product);
        // 返回创建后的商品（包含自动生成的 ID）
        return Result.success(created);
    }

    /**
     * 修改商品信息。
     *
     * @param id      商品ID
     * @param product 要更新的商品信息
     * @return 更新结果
     */
    // @PutMapping("/{id}") 处理 PUT 请求，路径：/api/product/1
    @PutMapping("/{id}")
    public Result<Void> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        // 将 URL 中的 ID 设置到对象中
        product.setId(id);
        // 调用 Service 修改商品
        productService.updateProduct(product);
        // 返回成功结果
        return Result.success();
    }

    /**
     * 删除商品（逻辑删除）。
     *
     * @param id 商品ID
     * @return 删除结果
     */
    // @DeleteMapping("/{id}") 处理 DELETE 请求，路径：/api/product/1
    @DeleteMapping("/{id}")
    public Result<Void> deleteProduct(@PathVariable Long id) {
        // 调用 Service 删除商品（逻辑删除）
        productService.deleteProduct(id);
        // 返回成功结果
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
    // @PutMapping("/{id}/onSale") 处理 PUT 请求，路径：/api/product/1/onSale
    @PutMapping("/{id}/onSale")
    public Result<Void> onSale(@PathVariable Long id) {
        // 调用 Service 上架商品
        productService.onSale(id);
        // 返回成功结果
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
    // @PutMapping("/{id}/offSale") 处理 PUT 请求，路径：/api/product/1/offSale
    @PutMapping("/{id}/offSale")
    public Result<Void> offSale(@PathVariable Long id) {
        // 调用 Service 下架商品
        productService.offSale(id);
        // 返回成功结果
        return Result.success();
    }
}
