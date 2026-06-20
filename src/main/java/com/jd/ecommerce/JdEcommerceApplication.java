package com.jd.ecommerce;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 电商系统主启动类。
 *
 * <p>该类是 Spring Boot 应用的入口，负责启动内嵌的 Tomcat 服务器并加载所有配置。
 * 通过 @SpringBootApplication 注解实现自动配置和组件扫描。</p>
 *
 * <p>启动流程：
 * <ol>
 *     <li>启动内嵌的 Tomcat 服务器（默认端口 8080）</li>
 *     <li>扫描 @Controller、@Service 等注解的类并注册为 Spring Bean</li>
 *     <li>自动配置数据库连接、安全设置等</li>
 *     <li>等待接收用户 HTTP 请求</li>
 * </ol></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
@SpringBootApplication
@MapperScan("com.jd.ecommerce.mapper")
public class JdEcommerceApplication {

    /**
     * 应用程序入口方法。
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(JdEcommerceApplication.class, args);
    }
}
