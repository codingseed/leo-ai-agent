package com.leo.leoaiagent.rag;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

/**
 * @author bxl
 * @version 1.0
 * @date 2025-08-08 16:19
 */
//@Configuration
public class DataSourceConfig {

    /**
     * 配置主数据源：MySQL
     * 对应 application.yaml 中 spring.datasource.primary 配置项
     */
//    @Primary
//    @Bean(name = "primaryDataSource")
//    @ConfigurationProperties(prefix = "spring.datasource.primary")
//    public DataSource primaryDataSource() {
//        return DataSourceBuilder.create()
//                .driverClassName("org.postgresql.Driver")
//                .url("jdbc:mysql://")
//                .username("")
//                .password("")
//                .driverClassName("com.mysql.cj.jdbc.Driver")
//                .build();
//    }

    /**
     * 配置从数据源：PostgreSQL（用于向量存储等 AI 相关功能）
     * 对应 application.yaml 中 spring.datasource.secondary 配置项
     */
    @Primary
    @Bean(name = "secondaryDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.secondary")
    public DataSource secondaryDataSource() {
        return DataSourceBuilder.create()
                .driverClassName("org.postgresql.Driver")
                .url("jdbc:postgresql://rm-cn-h6k4dszua00052po.rwlb.cn-chengdu.rds.aliyuncs.com:5432/leo_ai_agent")
                .username("my_user")
                .password("Bao123456")
                .driverClassName("org.postgresql.Driver")
                .build();
    }

    /**
     * 主数据源对应的 JdbcTemplate
     */
//    @Bean(name = "primaryJdbcTemplate")
//    public JdbcTemplate primaryJdbcTemplate(@Qualifier("primaryDataSource") DataSource dataSource) {
//        return new JdbcTemplate(dataSource);
//    }

    /**
     * 次要数据源对应的 JdbcTemplate（用于 PgVector 等向量数据库操作）
     */
    @Bean(name = "vectorJdbcTemplate")
    public JdbcTemplate vectorStoreJdbcTemplate(@Qualifier("secondaryDataSource") DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}