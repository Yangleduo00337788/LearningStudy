package com.jd.ecommerce.service;

import com.jd.ecommerce.entity.Product;

import java.util.List;

/**
 * 商品业务逻辑层接口。
 *
 * <p>定义商品相关的业务方法，具体实现在 {@link com.jd.ecommerce.service.impl.ProductServiceImpl} 中。</p>
 *
 * <p>职责说明：
 * <ul>
 *     <li>商品查询：获取所有商品、根据ID查询、根据分类查询</li>
 *     <li>商品管理：新增、修改、删除商品</li>
 *     <li>商品上下架：控制商品的展示状态</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
public interface ProductService {

    /**
     * 获取所有商品列表。
     *
     * @return 商品列表
     */
    List<Product> getAllProducts();

    /**
     * 根据商品ID查询商品详情。
     *
     * @param id 商品ID
     * @return 商品信息，不存在时返回 null
     */
    Product getProductById(Long id);

    /**
     * 根据分类ID获取该分类下的商品列表。
     *
     * @param categoryId 分类ID
     * @return 商品列表
     */
    List<Product> getProductsByCategoryId(Long categoryId);

    /**
     * 新增商品。
     *
     * @param product 商品信息
     * @return 新增后的商品信息（包含自动生成的ID）
     */
    Product createProduct(Product product);

    /**
     * 修改商品信息。
     *
     * @param product 包含要更新的数据，必须包含 id 字段
     */
    void updateProduct(Product product);

    /**
     * 删除商品（逻辑删除）。
     *
     * @param id 商品ID
     */
    void deleteProduct(Long id);

    /**
     * 商品上架。
     *
     * <p>将商品状态从"下架"(0)改为"上架"(1)，用户即可在前台看到该商品。</p>
     *
     * @param id 商品ID
     */
    void onSale(Long id);

    /**
     * 商品下架。
     *
     * <p>将商品状态从"上架"(1)改为"下架"(0)，用户将无法看到该商品。</p>
     *
     * @param id 商品ID
     */
    void offSale(Long id);
}
