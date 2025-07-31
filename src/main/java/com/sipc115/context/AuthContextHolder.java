package com.sipc115.context;

//存储当前线程的Authorization令牌上下文
public class AuthContextHolder {
    //每个线程独立存储一份令牌
    private static final ThreadLocal<String> AUTHORIZATION_HOLDER = new ThreadLocal<>();

    //设置当前线程令牌
    public static void setAuthorization(String authorization) {
        AUTHORIZATION_HOLDER.set(authorization);
    }

    //获取当前线程令牌
    public static String getAuthorization() {
        return AUTHORIZATION_HOLDER.get();
    }

    //清除当前线程令牌,否则内存泄漏
    public static void clear() {
        AUTHORIZATION_HOLDER.remove();
    }
}