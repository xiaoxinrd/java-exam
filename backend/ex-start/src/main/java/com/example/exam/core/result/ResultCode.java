package com.example.exam.core.result;

import lombok.Getter;

/**
 * ApiMsgEnum
 * 
 * 原生 Java 枚举没有 @Data 这种注解，@Data 只作用于普通 Class，枚举不能直接用；
 * 枚举常用 lombok 注解：@Getter（最常用），没有 @Setter、@Data、@NoArgsConstructor；
 * 枚举天生不允许无参构造、不允许 set 方法（枚举实例是常量，不允许修改字段），所以 @Data 对枚举完全无效甚至报错。
 */
@Getter
public enum ResultCode {
    SUCCESS(200, "操作成功"),
    FAIL(500, "操作失败"),
    NO_LOGIN(401, "未登录或Token失效"),
    NO_ROLE(403, "缺少对应角色"),
    NO_PERMISSION(403, "没有操作权限");

    private Integer code;
    private String msg;

    /**
     * 枚举的构造函数只能是 private(或者不写，也默认是private)
     * 因为枚举的成员都是固定的，无法动态添加的
     * 只能在内部使用，用于提前设置好成员
     * 
     * @param code
     * @param msg
     */
    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
