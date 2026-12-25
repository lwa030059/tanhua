package com.tanhua.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
import org.springframework.web.util.pattern.PathPatternParser;

/**
 * 跨域支持
 * 注意：生产环境不建议直接允许所有来源
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsWebFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedMethod("*");   //允许所有来源访问
        config.addAllowedOrigin("*");   //允许所有 HTTP 请求方法
        config.addAllowedHeader("*");   //允许所有请求头
        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource(new PathPatternParser());
        source.registerCorsConfiguration("/**", config);    //所有接口都注册跨域规则
        return new CorsWebFilter(source);   //通过 WebFlux 过滤器处理跨域请求
    }
}