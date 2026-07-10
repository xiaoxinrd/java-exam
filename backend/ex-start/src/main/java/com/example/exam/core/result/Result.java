package com.example.exam.core.result;

import java.io.Serializable;

import com.example.exam.core.result.ResultCode;
import lombok.Data;

/**
 * R
 * Resule 对象实现 Serializable
 * 1. 普通 SpringMVC 接口返回 JSON 给前端：不需要 Serializable
 * 平时写的 @GetMapping、@PostMapping 直接返回 R<T> 给前端，
 * 走 JSON 序列化（Jackson/Fastjson），和 Java 自带的 Serializable 完全无关。
 * 2. 必须实现 Serializable 的场景
 * 场景 A：微服务 RPC 远程调用（Dubbo / RMI / Spring Cloud 老版本序列化）
 * 服务 A 调用服务 B，接口返回 ，对象要通过网络二进制字节跨机器传输，
 * 底层用 JDK 原生序列化，此时必须实现 Serializable，否则调用直接抛 NotSerializableException。
 * 场景 B：把 R 对象存入 Redis（使用 Jdk 序列化器）
 * 场景 C：Tomcat Session 持久化、对象写入本地文件
 */
@Data
public class Result<T> implements Serializable {

    public static final Long serialVersionUID = 42L;

    private Integer code;
    private String msg;
    private T data;

    public static <T> Result<T> success(T data) {
        Result<T> r = new Result<>();
        r.setCode(ResultCode.SUCCESS.getCode());
        r.setMsg(ResultCode.SUCCESS.getMsg());
        r.setData(data);
        return r;
    }

    public static <T> Result<T> fail(ResultCode code) {
        Result<T> r = new Result<>();
        r.setCode(code.getCode());
        r.setMsg(code.getMsg());
        return r;
    }

    public static <T> Result<T> fail(ResultCode code, String msg) {
        Result<T> r = new Result<>();
        r.setCode(code.getCode());
        r.setMsg(msg);
        return r;
    }
}
