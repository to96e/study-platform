package util;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

public class DatabaseConnectionManager {
    public static DataSource createDataSource(){
        HikariConfig config = new HikariConfig();

        config.setJdbcUrl("jdbc:postgresql://localhost:5432/study_platform");
        config.setUsername("postgres");
        config.setPassword("root");
        config.setDriverClassName("org.postgresql");

//        config.setIdleTimeout(300000);
//        config.setMaxLifetime(1800000);
//        config.setConnectionTestQuery("SELECT 1");

        return new HikariDataSource(config);
    }

}
