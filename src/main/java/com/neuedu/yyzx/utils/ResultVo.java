package com.neuedu.yyzx.utils;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应封装。
 * <p>
 * 用于 {@code @ResponseBody} 的 AJAX 接口（分页、增删改、下拉数据等）。
 * 页面渲染类接口返回 Thymeleaf 视图名，不经过此类。
 *
 * @author neuedu
 */
@Data
public class ResultVo<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 是否成功 */
    private Boolean success;

    /** 状态码 */
    private Integer code;

    /** 提示消息 */
    private String message;

    /** 业务数据 */
    private T data;

    public ResultVo() {
    }

    public ResultVo(Boolean success, Integer code, String message, T data) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /** 成功（带数据） */
    public static <T> ResultVo<T> success(T data) {
        return new ResultVo<>(true, 200, "操作成功", data);
    }

    /** 成功（自定义消息 + 数据） */
    public static <T> ResultVo<T> success(String message, T data) {
        return new ResultVo<>(true, 200, message, data);
    }

    /** 成功（无数据） */
    public static <T> ResultVo<T> success() {
        return new ResultVo<>(true, 200, "操作成功", null);
    }

    /** 失败（自定义消息） */
    public static <T> ResultVo<T> fail(String message) {
        return new ResultVo<>(false, 500, message, null);
    }

    /** 失败（自定义消息 + 状态码） */
    public static <T> ResultVo<T> fail(String message, Integer code) {
        return new ResultVo<>(false, code, message, null);
    }

}
