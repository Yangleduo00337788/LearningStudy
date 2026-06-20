// 声明当前文件所属的包
package com.jd.ecommerce.service.impl;

// 导入 LambdaQueryWrapper：查询条件构建器
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

// 导入 Product 实体类
import com.jd.ecommerce.entity.Product;

// 导入 ProductMapper：数据访问层接口
import com.jd.ecommerce.mapper.ProductMapper;

// 导入 ProductService 接口
import com.jd.ecommerce.service.ProductService;

// 导入 @Autowired 和 @Service 注解
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// 导入 List 集合
import java.util.List;

/**
 * 商品业务逻辑层实现类。
 *
 * <p>实现 {@link ProductService} 接口，包含商品的增删改查及上下架具体业务逻辑。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Service 标记这是一个服务类
@Service

// implements ProductService 表示实现了 ProductService 接口
public class ProductServiceImpl implements ProductService {

    // @Autowired 自动注入 ProductMapper
    @Autowired
    private ProductMapper productMapper;

    /**
     * 获取所有商品列表。
     *
     * @return 商品列表
     */
    @Override
    public List<Product> getAllProducts() {
        // selectList(null) 查询所有商品
        // 等价于 SQL：SELECT * FROM product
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
        // selectById() 根据主键查询
        // 等价于 SQL：SELECT * FROM product WHERE id = ?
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
        // 创建查询条件
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        // 设置条件：WHERE category_id = ?
        wrapper.eq(Product::getCategoryId, categoryId);
        // 查询该分类下的所有商品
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
        // insert() 插入一条记录
        productMapper.insert(product);
        // 返回包含 ID 的对象
        return product;
    }

    /**
     * 修改商品信息。
     *
     * @param product 包含要更新的数据，必须包含 id 字段
     */
    @Override
    public void updateProduct(Product product) {
        // updateById() 根据 ID 更新
        productMapper.updateById(product);
    }

    /**
     * 删除商品（逻辑删除，将 deleted 字段设为 1）。
     *
     * @param id 商品ID
     */
    @Override
    public void deleteProduct(Long id) {
        // deleteById() 执行逻辑删除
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
        // 第一步：根据 ID 查询商品
        Product product = productMapper.selectById(id);

        // 第二步：设置商品状态为上架（1）
        product.setStatus(1);

        // 第三步：更新数据库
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
        // 第一步：根据 ID 查询商品
        Product product = productMapper.selectById(id);

        // 第二步：设置商品状态为下架（0）
        product.setStatus(0);

        // 第三步：更新数据库
        productMapper.updateById(product);
    }
}
