
package com.onlineshop;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfig {

    @Bean
    public DataSource dataSource() {
        HikariDataSource dataSource = new HikariDataSource();

        dataSource.setDriverClassName("org.h2.Driver");
        dataSource.setJdbcUrl(
                "jdbc:h2:file:/Users/melisovafatima/IdeaProjects/OnlineShopFinal/onlineshopdb;AUTO_SERVER=TRUE"
        );
        dataSource.setUsername("sa");
        dataSource.setPassword("");

        return dataSource;
    }
}
