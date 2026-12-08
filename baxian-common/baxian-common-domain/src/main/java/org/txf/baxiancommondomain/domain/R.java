package org.txf.baxiancommondomain.domain;

import lombok.Getter;
import lombok.Setter;
import org.txf.baxiancommondomain.contants.ResultCode;

@Getter
@Setter
public class R<T> {

    private int code;
    private String msg;
    private T data;

    /**
     * 响应结果
     * @param data 响应数据
     * @param code 响应编码
     * @param msg 响应消息
     * @return 响应报⽂
     * @param <T> 数据类型
     */
    private static <T> R<T> setRes(int code, String msg, T data) {
        R<T> res = new R<>();
        res.setCode(code);
        res.setMsg(msg);
        res.setData(data);
        return res;
    }

    /**
     * 成功响应
     *
     * @return 响应报⽂
     * @param <T> 数据类型
     */
    public static <T> R<T> ok() {
        return setRes(ResultCode.SUCCESS.getCode(),ResultCode.SUCCESS.getMsg(), null);
    }


    /**
     * 成功响应
     * @param data 响应数据
     * @return 响应报⽂
     * @param <T> 数据类型
     */
    public static <T> R<T> ok(T data) {
        return setRes(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMsg(), data);
    }


    /**
     * 成功响应
     * @param data 响应数据
     * @param msg 响应消息
     * @return 响应报⽂
     * @param <T> 数据类型
     */
    public static <T> R<T> ok(String msg, T data) {
        return setRes(ResultCode.SUCCESS.getCode(), msg, data);
    }

    /**
     * 失败响应
     * @return 响应报⽂
     * @param <T> 数据类型
     */
    public static <T> R<T> fail() {
        return setRes(ResultCode.ERROR_CODE.getCode(), ResultCode.ERROR_CODE.getMsg(), null);
    }

    /**
     * 失败响应
     * @param msg 响应消息
     * @return 响应报⽂
     * @param <T> 数据类型
     */
    public static <T> R<T> fail(String msg) {
        return setRes(ResultCode.ERROR_CODE.getCode(), msg, null);
    }

    /**
     * 失败响应
     * @param code 响应码
     * @param msg 响应消息
     * @return 响应报⽂
     * @param <T> 数据类型
     */
    public static <T> R<T> fail(int code, String msg) {
        return setRes(code, msg, null);
    }

    /**
     * 失败响应
     * @param data 响应数据
     * @param msg 响应消息
     * @return 响应报⽂
     * @param <T> 数据类型
     */
    public static <T> R<T> fail(String msg, T data) {
        return setRes(ResultCode.ERROR_CODE.getCode(), msg, data);
    }

    /**
     * 失败响应
     * @param data 响应数据
     * @return 响应报⽂
     * @param <T> 数据类型
     */
    public static <T> R<T> fail(T data) {
        return setRes(ResultCode.ERROR_CODE.getCode(), ResultCode.ERROR_CODE.getMsg(), data);
    }
}
