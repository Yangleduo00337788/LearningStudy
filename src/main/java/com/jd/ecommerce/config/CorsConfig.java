package com.jd.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 跨域配置类。
 *
 * <p>解决前端和后端运行在不同端口时的跨域访问问题。</p>
 *
 * <p>什么是跨域？
 * <ul>
 *     <li>前端运行在 http://localhost:3000</li>
 *     <li>后端运行在 http://localhost:8080</li>
 *     <li>浏览器会阻止前端直接访问后端，这就是"跨域问题"</li>
 * </ul></p>
 *
 * <p>解决方案：在后端配置 CorsFilter，允许前端访问。</p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@Configuration
public class CorsConfig {

    /**
     * 创建跨域过滤器。
     *
     * <p>配置说明：
     * <ul>
     *     <li>addAllowedOriginPattern("*") - 允许所有来源访问</li>
     *     <li>addAllowedHeader("*") - 允许所有请求头</li>
     *     <li>addAllowedMethod("*") - 允许所有 HTTP 方法</li>
     *     <li>setAllowCredentials(true) - 允许携带 Cookie</li>
     * </ul></p>
     *
     * @return 跨域过滤器
     */
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOriginPattern("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
