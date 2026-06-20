package com.jd.ecommerce.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户实体类。
 *
 * <p>对应数据库中的 user 表，包含用户的基本信息。</p>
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
@Data
@TableName("user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID，数据库自增主键。
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户名，唯一，用于登录。
     */
    private String username;

    /**
     * 密码。
     */
    private String password;

    /**
     * 用户昵称。
     */
    private String nickname;

    /**
     * 邮箱。
     */
    private String email;

    /**
     * 手机号。
     */
    private String phone;

    /**
     * 用户状态：0-禁用，1-正常。
     */
    private Integer status;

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
