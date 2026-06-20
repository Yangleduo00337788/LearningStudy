// 声明当前文件所属的包
package com.jd.ecommerce.mapper;

// 导入 BaseMapper：MyBatis-Plus 提供的基础 Mapper 接口
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

// 导入 Product 实体类
import com.jd.ecommerce.entity.Product;

// 导入 Mapper 注解
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品数据访问层接口。
 *
 * <p>继承 BaseMapper，自动获得 MyBatis-Plus 提供的基本 CRUD 操作方法。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Mapper 标记这是一个数据访问接口
@Mapper
// extends BaseMapper<Product> 继承基础 CRUD 操作，泛型指定操作 Product 表
public interface ProductMapper extends BaseMapper<Product> {
    // 不需要写任何代码，BaseMapper 已提供所有基本操作
}
