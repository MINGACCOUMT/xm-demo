package com.neuedu.yyzx.config;

import com.neuedu.yyzx.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Spring MVC 配置：注册登录拦截器、跨域、静态资源映射。
 *
 * @author neuedu
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/login", "/login.html",
                        "/user/login",
                        "/static/**", "/layui/**", "/font-awesome/**", "/js/**", "/css/**", "/images/**",
                        "/swagger-resources/**", "/webjars/**", "/v2/**", "/doc.html",
                        "/error"
                );
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Thymeleaf 同源渲染通常无需跨域，此处保留以备 AJAX 调用或后续接口分离场景
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }

}
