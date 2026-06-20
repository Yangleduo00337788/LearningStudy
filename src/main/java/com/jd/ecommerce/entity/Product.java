// 声明当前文件所属的包
package com.jd.ecommerce.entity;

// 导入 MyBatis-Plus 注解
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

// 导入 Lombok 的 Data 注解
import lombok.Data;

// 导入 Serializable 接口
import java.io.Serializable;

// 导入 BigDecimal：高精度小数类型，用于金额计算避免精度问题
import java.math.BigDecimal;

// 导入 LocalDateTime 日期时间类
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
 *     <li>subtitle - 商品副标题</li>
 *     <li>mainImage - 商品主图 URL</li>
 *     <li>detail - 商品详情</li>
 *     <li>price - 商品价格（BigDecimal确保精度）</li>
 *     <li>stock - 库存数量</li>
 *     <li>status - 状态：0-下架，1-上架</li>
 *     <li>sales - 销量</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Data 自动生成 getter/setter 等方法
@Data
// @TableName 指定对应的数据库表名
@TableName("product")

// implements Serializable 支持序列化
public class Product implements Serializable {

    // 序列化版本号
    private static final long serialVersionUID = 1L;

    // 商品ID，数据库自增主键
    @TableId(type = IdType.AUTO)
    private Long id;

    // 所属分类ID：表示这个商品属于哪个分类
    // 例如：categoryId=4 表示这个商品属于"华为"分类
    // 关联 category 表的 id 字段
    private Long categoryId;

    // 商品名称：商品的显示名称
    // 例如："华为Mate 60"、"iPhone 15"
    private String name;

    // 商品副标题：商品的简短描述
    // 例如："5G手机 麒麟芯片"、"全新未拆封"
    private String subtitle;

    // 商品主图：商品列表中显示的图片
    // 存储图片的 URL 地址
    // 例如："https://img.example.com/product/1.jpg"
    private String mainImage;

    // 商品详情：商品的详细介绍
    // 支持 HTML 格式，可以包含图片、文字、表格等
    // 例如：商品参数、使用说明、售后政策等
    private String detail;

    // 商品价格：使用 BigDecimal 类型
    // 为什么不用 double/float？
    // 因为浮点数有精度问题：0.1 + 0.2 = 0.30000000000000004
    // BigDecimal 是精确计算，0.1 + 0.2 = 0.3
    // 金额计算必须用 BigDecimal，否则会出现账目错误
    private BigDecimal price;

    // 库存数量：当前商品的库存
    // 例如：stock=100 表示还有 100 件库存
    // 下单时会扣减库存，库存为 0 时不允许下单
    private Integer stock;

    // 商品状态：控制商品是否在前台展示
    // 0 - 下架（用户看不到这个商品）
    // 1 - 上架（用户可以看到并购买）
    private Integer status;

    // 销量：记录商品的销售数量
    // 每次下单成功后会增加
    // 用于排序和统计
    private Integer sales;

    // 创建时间：记录商品上架时间
    private LocalDateTime createTime;

    // 更新时间：记录最后一次修改时间
    private LocalDateTime updateTime;

    // 逻辑删除标记
    // 0 - 未删除（正常显示）
    // 1 - 已删除（查询时自动过滤）
    private Integer deleted;
}
