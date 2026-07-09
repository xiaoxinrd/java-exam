package com.example.exam.core.auth.context;

import com.example.exam.core.auth.context.LoginUser;
import java.lang.ThreadLocal;

/**
 * 线程隔离存储登录用户
 * LoginContext
 */
public class LoginContext {

    private static final ThreadLocal<LoginUser> LOCAL = new ThreadLocal<>();
    
    public static void set(LoginUser loginUser) {
        LOCAL.set(loginUser);
    }

    public static LoginUser get() {
        return LOCAL.get();
    }

    public static void remove() {
        LOCAL.remove();
    }
}
