// 声明当前文件所属的包
// entity 包存放实体类，每个实体类对应数据库中的一张表
package com.jd.ecommerce.entity;

// 导入 MyBatis-Plus 的 IdType 枚举：定义主键生成策略
import com.baomidou.mybatisplus.annotation.IdType;

// 导入 MyBatis-Plus 的 TableId 注解：标记主键字段
import com.baomidou.mybatisplus.annotation.TableId;

// 导入 MyBatis-Plus 的 TableName 注解：指定实体类对应的数据库表名
import com.baomidou.mybatisplus.annotation.TableName;

// 导入 Lombok 的 Data 注解：自动生成 getter/setter/toString/equals/hashCode 方法
import lombok.Data;

// 导入 Serializable 接口：支持序列化（将对象转换为字节流，用于网络传输或缓存）
import java.io.Serializable;

// 导入 LocalDateTime 类：Java 8 的日期时间类，比 Date 更安全
import java.time.LocalDateTime;

/**
 * 用户实体类。
 *
 * <p>对应数据库中的 user 表，包含用户的基本信息。
 * 每个字段对应数据库表中的一列。</p>
 *
 * <p>字段说明：
 * <ul>
 *     <li>id - 用户唯一标识，数据库自增主键</li>
 *     <li>username - 用户名，唯一，用于登录</li>
 *     <li>password - 密码，实际项目中应使用 BCrypt 加密存储</li>
 *     <li>nickname - 用户昵称，可为空</li>
 *     <li>email - 邮箱，可为空</li>
 *     <li>phone - 手机号，可为空</li>
 *     <li>status - 状态：0-禁用，1-正常</li>
 *     <li>createTime - 创建时间，数据库自动填充</li>
 *     <li>updateTime - 更新时间，数据库自动填充</li>
 *     <li>deleted - 逻辑删除标记：0-未删除，1-已删除</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Data 是 Lombok 注解，编译时自动生成以下方法：
// - getter 方法：获取字段值，如 getUsername()
// - setter 方法：设置字段值，如 setUsername("zhangsan")
// - toString() 方法：打印对象信息
// - equals() 方法：比较两个对象是否相等
// - hashCode() 方法：计算对象的哈希值
@Data

// @TableName 告诉 MyBatis-Plus："这个类对应数据库的哪张表"
// 如果类名和表名一致，可以省略这个注解
// 这里用 "user" 是因为 MySQL 在某些系统中表名是小写的
@TableName("user")

// implements Serializable 表示这个类支持序列化
// 序列化：将 Java 对象转换为字节流，可以保存到文件或通过网络传输
// 反序列化：将字节流转换回 Java 对象
// 实现 Serializable 接口需要定义 serialVersionUID（序列化版本号）
public class User implements Serializable {

    // 序列化版本号：用于验证序列化和反序列化的类是否一致
    // 如果类结构发生变化，应该更新这个版本号
    // 1L 表示版本号为 1
    private static final long serialVersionUID = 1L;

    // 用户ID，数据库自增主键
    // @TableId 告诉 MyBatis-Plus："这个字段是主键"
    // type = IdType.AUTO 表示主键由数据库自增生成，不需要手动设置
    // 插入数据后，MyBatis-Plus 会自动把生成的 ID 回填到这个字段
    @TableId(type = IdType.AUTO)
    private Long id;

    // 用户名：用于登录，数据库设置了唯一约束（不能重复）
    // String 类型：Java 中的字符串类型
    private String username;

    // 密码：存储用户密码
    // 注意：实际项目中应该使用 BCrypt 等加密算法存储密文
    // 这里为了学习方便，暂时存储明文
    private String password;

    // 用户昵称：显示名称，可为空
    // 例如：张三、小明
    private String nickname;

    // 邮箱：用户邮箱地址，可为空
    // 例如：zhangsan@example.com
    private String email;

    // 手机号：用户手机号码，可为空
    // 例如：13800138000
    private String phone;

    // 用户状态：控制账号是否可用
    // 0 - 禁用（账号被封禁，无法登录）
    // 1 - 正常（可以正常使用）
    private Integer status;

    // 创建时间：记录用户注册时间
    // LocalDateTime 是 Java 8 的日期时间类，比旧的 Date 类更安全
    // 数据库会在插入时自动填充这个字段（通过 MyBatis-Plus 配置）
    private LocalDateTime createTime;

    // 更新时间：记录最后一次修改时间
    // 数据库会在更新时自动填充这个字段（通过 MyBatis-Plus 配置）
    private LocalDateTime updateTime;

    // 逻辑删除标记：控制数据是否"可见"
    // 0 - 未删除（正常显示）
    // 1 - 已删除（查询时自动过滤，数据仍在数据库中）
    // 逻辑删除的好处：数据可以恢复，审计追踪
    private Integer deleted;
}
