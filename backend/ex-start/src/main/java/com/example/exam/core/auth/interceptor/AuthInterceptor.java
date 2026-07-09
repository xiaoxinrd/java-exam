package com.example.exam.core.auth.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import com.example.exam.core.auth.annotation.RequireLogin;
import com.example.exam.core.auth.context.LoginContext;
import com.example.exam.core.auth.context.LoginUser;
import com.example.exam.core.auth.token.TokenUtil;
import com.example.exam.core.exception.AuthException;
import com.example.exam.core.result.ResultCode;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    public static final String HEADER_TOKEN = "Authorization";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        // 非Controller方法直接放行
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod method = (HandlerMethod) handler;

        // 1.判断当前接口是否需要登录
        boolean needLogin = isNeedLogin(method);
        //  不需要登录
        if (!needLogin) {
            return true;
        }

        String token = request.getHeader(HEADER_TOKEN);
        if(token == null) {
            throw new AuthException(ResultCode.NO_LOGIN,"token 不存在");
        }

        LoginUser loginUser = null;

        if (token != null) {
            loginUser = TokenUtil.getLoginUserByToken(token);
        }

        // 获取 loginUser 失败
        if (loginUser == null || !(loginUser instanceof LoginUser)) {
            throw new AuthException(ResultCode.NO_LOGIN);
        }

        LoginContext.set(loginUser);

        // 2.角色校验
        // 3.权限校验
        return true;

    }

    /**
     * 是否需要登录
     * @param method
     * @return
     */
    private boolean isNeedLogin(HandlerMethod method) {
        RequireLogin methodAnno = method.getMethodAnnotation(RequireLogin.class);
        RequireLogin classAnno = method.getBeanType().getAnnotation(RequireLogin.class);

        // method 注解校验
        if(methodAnno != null) {
            boolean value = methodAnno.value();
            return value;
        }

        // 类校验
        if(classAnno != null) {
            boolean value = classAnno.value();
            return value;
        }


        // 默认要求登录
        return true;
    }

}
