package com.jd.ecommerce.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品实体类。
 *
 * <p>对应数据库中的 product 表，包含商品的完整信息。</p>
 *
 * <p>字段说明：
 * <ul>
 *     <li>id - 商品唯一标识</li>
 *     <li>categoryId - 所属分类ID，关联 category 表</li>
 *     <li>name - 商品名称</li>
 *     <li>subtitle - 商品副标题，如"5G手机 麒麟芯片"</li>
 *     <li>mainImage - 商品主图 URL</li>
 *     <li>detail - 商品详情，支持 HTML 格式</li>
 *     <li>price - 商品价格，使用 BigDecimal 避免浮点精度问题</li>
 *     <li>stock - 库存数量</li>
 *     <li>status - 状态：0-下架，1-上架</li>
 *     <li>sales - 销量</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@Data
@TableName("product")
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 商品ID，数据库自增主键。
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 所属分类ID。
     */
    private Long categoryId;

    /**
     * 商品名称。
     */
    private String name;

    /**
     * 商品副标题。
     */
    private String subtitle;

    /**
     * 商品主图 URL。
     */
    private String mainImage;

    /**
     * 商品详情。
     */
    private String detail;

    /**
     * 商品价格。使用 BigDecimal 确保金额计算精度。
     */
    private BigDecimal price;

    /**
     * 库存数量。
     */
    private Integer stock;

    /**
     * 商品状态：0-下架，1-上架。
     */
    private Integer status;

    /**
     * 销量。
     */
    private Integer sales;

    /**
     * 创建时间。
     */
    private LocalDateTime createTime;

    /**
     * 更新时间。
     */
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标记：0-未删除，1-已删除。
     */
    private Integer deleted;
}
