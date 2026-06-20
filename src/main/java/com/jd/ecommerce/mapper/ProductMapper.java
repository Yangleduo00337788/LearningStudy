package com.jd.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jd.ecommerce.entity.Product;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品数据访问层接口。
 *
 * <p>继承 BaseMapper，自动获得 MyBatis-Plus 提供的基本 CRUD 操作方法。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {
}
