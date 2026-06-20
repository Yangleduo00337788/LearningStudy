// 声明当前文件所属的包
// util 包存放工具类，提供通用功能
package com.jd.ecommerce.util;

// 导入 Lombok 的 Data 注解：自动生成 getter/setter 等方法
import lombok.Data;

// 导入 Serializable 接口：支持序列化
import java.io.Serializable;

/**
 * 统一返回结果类。
 *
 * <p>所有 API 接口都使用该类包装返回结果，确保响应格式统一。</p>
 *
 * <p>响应格式示例：
 * <pre>
 * 成功：{"code": 200, "message": "success", "data": {...}}
 * 失败：{"code": 500, "message": "用户不存在", "data": null}
 * </pre></p>
 *
 * <p>状态码说明：
 * <ul>
 *     <li>200 - 请求成功</li>
 *     <li>400 - 请求参数错误</li>
 *     <li>401 - 未登录</li>
 *     <li>403 - 无权限</li>
 *     <li>500 - 服务器内部错误</li>
 * </ul></p>
 *
 * @param <T> 泛型，表示返回数据的类型
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Data 自动生成 getter/setter/toString/equals/hashCode 方法
@Data

// implements Serializable 支持序列化
public class Result<T> implements Serializable {

    // 序列化版本号
    private static final long serialVersionUID = 1L;

    /**
     * 响应状态码。
     * 200-成功，400-参数错误，401-未登录，403-无权限，500-服务器错误
     */
    private Integer code;

    /**
     * 提示信息。成功时为 "success"，失败时为具体的错误描述。
     */
    private String message;

    /**
     * 返回数据。成功时返回具体数据，失败时为 null。
     * 泛型 <T> 表示可以是任何类型：User、List、String 等
     */
    private T data;

    /**
     * 私有构造方法，防止外部直接创建 Result 对象。
     * 必须通过静态工厂方法（success/error）创建。
     */
    private Result() {
    }

    /**
     * 创建成功结果（带数据）。
     *
     * @param data 返回数据
     * @param <T>  数据类型
     * @return 包装后的成功结果
     */
    // 静态工厂方法：通过类名直接调用，如 Result.success(user)
    // <T> 是泛型方法声明，表示返回值类型由参数决定
    public static <T> Result<T> success(T data) {
        // 创建 Result 对象
        Result<T> result = new Result<>();
        // 设置状态码为 200（成功）
        result.setCode(200);
        // 设置提示信息为 "success"
        result.setMessage("success");
        // 设置返回数据
        result.setData(data);
        // 返回结果
        return result;
    }

    /**
     * 创建成功结果（不带数据）。
     *
     * @param <T> 数据类型
     * @return 包装后的成功结果
     */
    public static <T> Result<T> success() {
        // 调用带参数的 success 方法，data 传 null
        return success(null);
    }

    /**
     * 创建失败结果（默认状态码 500）。
     *
     * @param message 错误信息
     * @param <T>     数据类型
     * @return 包装后的失败结果
     */
    public static <T> Result<T> error(String message) {
        Result<T> result = new Result<>();
        // 设置状态码为 500（服务器错误）
        result.setCode(500);
        // 设置错误信息
        result.setMessage(message);
        return result;
    }

    /**
     * 创建失败结果（自定义状态码）。
     *
     * @param code    状态码
     * @param message 错误信息
     * @param <T>     数据类型
     * @return 包装后的失败结果
     */
    public static <T> Result<T> error(Integer code, String message) {
        Result<T> result = new Result<>();
        // 设置自定义状态码
        result.setCode(code);
        // 设置错误信息
        result.setMessage(message);
        return result;
    }
}
