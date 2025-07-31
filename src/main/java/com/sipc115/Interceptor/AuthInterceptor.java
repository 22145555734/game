package com.sipc115.Interceptor;

import com.sipc115.context.AuthContextHolder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    //获取Authorization,存入ThreadLocal
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        System.out.println("进入AuthInterceptor拦截器");
        String authorization = request.getHeader("Authorization");
        if (authorization != null && !authorization.trim().isEmpty()) {
            AuthContextHolder.setAuthorization(authorization);
        }
        return true;
    }

    //请求结束后清除ThreadLocal，防内存泄漏
    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler, Exception ex) {

        AuthContextHolder.clear();
    }
}