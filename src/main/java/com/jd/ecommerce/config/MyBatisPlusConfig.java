package com.jd.ecommerce.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
@Configuration
public class MyBatisPlusConfig {

    /**
     * 配置分页拦截器。
     *
     * @return MybatisPlusInterceptor 分页拦截器
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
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
    @Bean
    public MetaObjectHandler metaObjectHandler() {
        return new MetaObjectHandler() {
            /**
             * 新增操作时的自动填充。
             */
            @Override
            public void insertFill(MetaObject metaObject) {
                this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
                this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
            }

            /**
             * 更新操作时的自动填充。
             */
            @Override
            public void updateFill(MetaObject metaObject) {
                this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
            }
        };
    }
}
