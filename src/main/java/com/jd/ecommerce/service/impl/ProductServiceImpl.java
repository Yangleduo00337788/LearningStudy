package com.jd.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jd.ecommerce.entity.Product;
import com.jd.ecommerce.mapper.ProductMapper;
import com.jd.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商品业务逻辑层实现类。
 *
 * <p>实现 {@link ProductService} 接口，包含商品的增删改查及上下架具体业务逻辑。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@Service
public class ProductServiceImpl implements ProductService {

    /**
     * 商品数据访问对象，由 Spring 自动注入。
     */
    @Autowired
    private ProductMapper productMapper;

    /**
     * 获取所有商品列表。
     *
     * @return 商品列表
     */
    @Override
    public List<Product> getAllProducts() {
        return productMapper.selectList(null);
    }

    /**
     * 根据商品ID查询商品详情。
     *
     * @param id 商品ID
     * @return 商品信息，不存在时返回 null
     */
    @Override
    public Product getProductById(Long id) {
        return productMapper.selectById(id);
    }

    /**
     * 根据分类ID获取该分类下的商品列表。
     *
     * @param categoryId 分类ID
     * @return 商品列表
     */
    @Override
    public List<Product> getProductsByCategoryId(Long categoryId) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getCategoryId, categoryId);
        return productMapper.selectList(wrapper);
    }

    /**
     * 新增商品。
     *
     * @param product 商品信息
     * @return 新增后的商品信息（包含自动生成的ID）
     */
    @Override
    public Product createProduct(Product product) {
        productMapper.insert(product);
        return product;
    }

    /**
     * 修改商品信息。
     *
     * @param product 包含要更新的数据，必须包含 id 字段
     */
    @Override
    public void updateProduct(Product product) {
        productMapper.updateById(product);
    }

    /**
     * 删除商品（逻辑删除，将 deleted 字段设为 1）。
     *
     * @param id 商品ID
     */
    @Override
    public void deleteProduct(Long id) {
        productMapper.deleteById(id);
    }

    /**
     * 商品上架。
     *
     * <p>将商品状态从"下架"(0)改为"上架"(1)。</p>
     *
     * @param id 商品ID
     */
    @Override
    public void onSale(Long id) {
        Product product = productMapper.selectById(id);
        product.setStatus(1);
        productMapper.updateById(product);
    }

    /**
     * 商品下架。
     *
     * <p>将商品状态从"上架"(1)改为"下架"(0)。</p>
     *
     * @param id 商品ID
     */
    @Override
    public void offSale(Long id) {
        Product product = productMapper.selectById(id);
        product.setStatus(0);
        productMapper.updateById(product);
    }
}
