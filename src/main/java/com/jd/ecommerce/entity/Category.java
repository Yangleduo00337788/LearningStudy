// 声明当前文件所属的包
// entity 包存放实体类
package com.jd.ecommerce.entity;

// 导入 MyBatis-Plus 注解
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

// 导入 Lombok 的 Data 注解
import lombok.Data;

// 导入 Serializable 接口
import java.io.Serializable;

// 导入 LocalDateTime 日期时间类
import java.time.LocalDateTime;

/**
 * 商品分类实体类。
 *
 * <p>对应数据库中的 category 表，支持多级分类结构。
 * 例如：电子产品 → 手机 → 华为</p>
 *
 * <p>分类层级示例：
 * <pre>
 * 电子产品（level=1, parentId=0）  ← 顶级分类
 * ├── 手机（level=2, parentId=1）  ← 二级分类
 * │   ├── 华为（level=3, parentId=2）  ← 三级分类
 * │   └── 苹果（level=3, parentId=2）  ← 三级分类
 * └── 电脑（level=2, parentId=1）  ← 二级分类
 * </pre></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Data 自动生成 getter/setter 等方法
@Data
// @TableName 指定对应的数据库表名
@TableName("category")

// implements Serializable 支持序列化
public class Category implements Serializable {

    // 序列化版本号
    private static final long serialVersionUID = 1L;

    // 分类ID，数据库自增主键
    // @TableId(type = IdType.AUTO) 表示主键由数据库自增
    @TableId(type = IdType.AUTO)
    private Integer id;

    // 分类名称
    // 例如："电子产品"、"手机"、"华为"
    private String name;

    // 父分类ID：表示当前分类的上级分类
    // 0 表示顶级分类（没有父分类）
    // 非0 表示子分类（值为父分类的ID）
    // 例如："手机"的 parentId 是"电子产品"的 id
    private Integer parentId;

    // 层级：表示当前分类在树形结构中的层级
    // 1 - 顶级分类（如：电子产品）
    // 2 - 二级分类（如：手机、电脑）
    // 3 - 三级分类（如：华为、苹果）
    private Integer level;

    // 排序：控制分类的显示顺序
    // 数值越小越靠前
    // 例如：1-手机，2-电脑，手机会显示在电脑前面
    private Integer sort;

    // 分类图标：存储图标的 URL 地址
    // 可为空，如果为空则不显示图标
    private String icon;

    // 创建时间：记录分类创建时间
    // 数据库自动填充
    private LocalDateTime createTime;

    // 更新时间：记录最后一次修改时间
    // 数据库自动填充
    private LocalDateTime updateTime;

    // 逻辑删除标记
    // 0 - 未删除（正常显示）
    // 1 - 已删除（查询时自动过滤）
    private Integer deleted;
}
