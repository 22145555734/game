package com.sipc115.config;


import com.sipc115.Interceptor.AuthInterceptor;
import com.sipc115.Interceptor.LoginCheckInterceptor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Resource
    private LoginCheckInterceptor loginCheckInterceptor;

    @Resource
    private AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginCheckInterceptor)
                .addPathPatterns("/rank")
                .excludePathPatterns("/user/login", "/user/register");
        //注册认证信息拦截器
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/user/allBadgeStates","/user/updateBadgeState")
                .excludePathPatterns("/user/login", "/user/register","/rank");
    }

}
