// 声明当前文件所属的包
package com.jd.ecommerce.config;

// 导入 MyBatis-Plus 的 DbType 枚举：指定数据库类型
import com.baomidou.mybatisplus.annotation.DbType;

// 导入 MetaObjectHandler：MyBatis-Plus 的自动填充处理器
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;

// 导入 MybatisPlusInterceptor：MyBatis-Plus 的拦截器
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;

// 导入 PaginationInnerInterceptor：分页拦截器
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;

// 导入 MetaObject：MyBatis 的元对象，用于反射操作
import org.apache.ibatis.reflection.MetaObject;

// 导入 Spring 的配置注解
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// 导入 LocalDateTime：Java 8 的日期时间类
import java.time.LocalDateTime;

/**
 * MyBatis-Plus 配置类。
 *
 * <p>配置分页插件和自动填充功能。</p>
 *
 * <p>分页插件：
 * <ul>
 *     <li>支持 MySQL 的 LIMIT 分页查询</li>
 *     <li>例如：查询第1页，每页10条数据</li>
 *     <li>SQL：SELECT * FROM user LIMIT 0, 10</li>
 * </ul></p>
 *
 * <p>自动填充：
 * <ul>
 *     <li>新增时自动设置 createTime 和 updateTime</li>
 *     <li>修改时自动更新 updateTime</li>
 * </ul></p>
 *
 * @author JD E-Commerce Team
 * @since 1.0.0
 */
// @Configuration 告诉 Spring 这是一个配置类
@Configuration
public class MyBatisPlusConfig {

    /**
     * 配置分页拦截器。
     *
     * @return MybatisPlusInterceptor 分页拦截器
     */
    // @Bean 将返回值注册为 Spring Bean
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        // 创建拦截器
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();

        // 添加分页拦截器
        // DbType.MYSQL 指定数据库类型为 MySQL
        // 分页拦截器会自动在 SQL 后面添加 LIMIT 子句
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));

        return interceptor;
    }

    /**
     * 配置自动填充处理器。
     *
     * <p>在执行 INSERT 时自动填充 createTime 和 updateTime。
     * 在执行 UPDATE 时自动填充 updateTime。</p>
     *
     * @return MetaObjectHandler 自动填充处理器
     */
    // @Bean 将返回值注册为 Spring Bean
    @Bean
    public MetaObjectHandler metaObjectHandler() {
        // 返回一个匿名内部类实现 MetaObjectHandler 接口
        return new MetaObjectHandler() {
            /**
             * 新增操作时的自动填充。
             *
             * @param metaObject MyBatis 的元对象
             */
            @Override
            public void insertFill(MetaObject metaObject) {
                // 自动填充 createTime 为当前时间
                this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
                // 自动填充 updateTime 为当前时间
                this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
            }

            /**
             * 更新操作时的自动填充。
             *
             * @param metaObject MyBatis 的元对象
             */
            @Override
            public void updateFill(MetaObject metaObject) {
                // 自动更新 updateTime 为当前时间
                this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
            }
        };
    }
}
