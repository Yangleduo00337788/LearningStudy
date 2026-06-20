package com.jd.ecommerce.util;

import lombok.Data;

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
@Data
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 响应状态码。
     */
    private Integer code;

    /**
     * 提示信息。成功时为 "success"，失败时为具体的错误描述。
     */
    private String message;

    /**
     * 返回数据。成功时返回具体数据，失败时为 null。
     */
    private T data;

    /**
     * 私有构造方法，防止外部直接创建。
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
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }

    /**
     * 创建成功结果（不带数据）。
     *
     * @param <T> 数据类型
     * @return 包装后的成功结果
     */
    public static <T> Result<T> success() {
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
        result.setCode(500);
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
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
}
