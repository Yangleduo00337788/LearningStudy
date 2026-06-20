package com.jd.ecommerce.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 商品分类实体类。
 *
 * <p>对应数据库中的 category 表，支持多级分类结构。</p>
 *
 * <p>分类层级示例：
 * <pre>
 * 电子产品（level=1, parentId=0）
 * ├── 手机（level=2, parentId=1）
 * │   ├── 华为（level=3, parentId=2）
 * │   └── 苹果（level=3, parentId=2）
 * └── 电脑（level=2, parentId=1）
 * </pre></p>
 *
 * <p>字段说明：
 * <ul>
 *     <li>id - 分类唯一标识</li>
 *     <li>name - 分类名称</li>
 *     <li>parentId - 父分类ID，0 表示顶级分类</li>
 *     <li>level - 层级：1-顶级，2-二级，3-三级</li>
 *     <li>sort - 排序，数值越小越靠前</li>
 *     <li>icon - 分类图标 URL</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@Data
@TableName("category")
public class Category implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 分类ID，数据库自增主键。
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 分类名称。
     */
    private String name;

    /**
     * 父分类ID。0 表示顶级分类，非0 表示子分类。
     */
    private Integer parentId;

    /**
     * 层级：1-顶级，2-二级，3-三级。
     */
    private Integer level;

    /**
     * 排序，数值越小越靠前。
     */
    private Integer sort;

    /**
     * 分类图标 URL。
     */
    private String icon;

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
