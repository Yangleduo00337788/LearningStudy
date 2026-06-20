// 声明当前文件所属的包
// config 包存放配置类，用于配置 Spring 的各种功能
package com.jd.ecommerce.config;

// 导入 Spring 的配置注解
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// 导入跨域相关的类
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
// @Configuration 告诉 Spring："这是一个配置类，请在启动时加载"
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
    // @Bean 告诉 Spring："请调用这个方法，把返回值注册为 Bean"
    // Spring 会自动调用这个方法，创建 CorsFilter 实例并管理
    @Bean
    public CorsFilter corsFilter() {
        // 创建跨域配置对象
        CorsConfiguration config = new CorsConfiguration();

        // 允许所有来源访问
        // "*" 表示允许任何网站访问你的后端
        // 在生产环境中应该指定具体的域名，如 "http://localhost:3000"
        config.addAllowedOriginPattern("*");

        // 允许所有请求头
        // 例如：Content-Type, Authorization, X-Custom-Header 等
        config.addAllowedHeader("*");

        // 允许所有 HTTP 方法
        // GET, POST, PUT, DELETE, OPTIONS 等
        config.addAllowedMethod("*");

        // 允许携带 Cookie
        // 如果前端需要传递 Cookie（如登录状态），必须设置为 true
        config.setAllowCredentials(true);

        // 创建 URL 配置源
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        // 对所有路径应用跨域配置
        // "/**" 表示所有路径
        source.registerCorsConfiguration("/**", config);

        // 返回跨域过滤器
        return new CorsFilter(source);
    }
}
