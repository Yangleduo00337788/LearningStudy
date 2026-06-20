// 声明当前文件所属的包（类似文件夹路径）
// 包的作用：把相关代码组织在一起，避免类名冲突
// com.jd.ecommerce 表示这个文件在 com/jd/ecommerce 目录下
package com.jd.ecommerce;

// 导入 MapperScan 注解：扫描指定包下的所有 Mapper 接口
// 作用：让 Spring 自动识别并注册 Mapper 接口为 Bean
import org.mybatis.spring.annotation.MapperScan;

// 导入 Spring Boot 的启动类
// SpringApplication 是 Spring Boot 的核心启动工具
import org.springframework.boot.SpringApplication;

// 导入 SpringBootApplication 注解
// 这是一个组合注解，包含三个功能：
// 1. @Configuration - 标记这是一个配置类
// 2. @EnableAutoConfiguration - 启用自动配置
// 3. @ComponentScan - 启用组件扫描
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
// @SpringBootApplication 告诉 Spring Boot："这个类是整个程序的入口，请帮我自动配置一切"
@SpringBootApplication

// @MapperScan 告诉 Spring："请扫描 com.jd.ecommerce.mapper 包下所有接口"
// 找到所有带 @Mapper 注解的接口，自动创建实例并注册为 Spring Bean
// 这样其他类就可以用 @Autowired 注入这些 Mapper 了
@MapperScan("com.jd.ecommerce.mapper")

// 主类定义：程序从这里开始执行
// 类名 UpperCamelCase（大驼峰）：JdEcommerceApplication
public class JdEcommerceApplication {

    // main 方法：Java 程序的入口点
    // JVM（Java虚拟机）启动时会自动调用这个方法
    // args 是命令行参数数组，可以从外部传入配置参数
    public static void main(String[] args) {

        // SpringApplication.run() 做了以下事情：
        // 1. 启动内嵌的 Tomcat 服务器，让网站可以被浏览器访问
        // 2. 扫描所有 @Controller、@Service 等注解的类
        // 3. 自动配置数据库连接、安全设置等
        // 4. 等待接收用户的 HTTP 请求
        //
        // 第一个参数：主启动类的 Class 对象，告诉 Spring 从哪里开始扫描
        // 第二个参数：命令行参数
        SpringApplication.run(JdEcommerceApplication.class, args);
    }
}
