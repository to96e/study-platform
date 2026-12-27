package com.onetarget.studyplatform.util;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

public class DatabaseConnectionManager {

    private DatabaseConnectionManager(){};

    private static class DataSourceHolder {
        private static final HikariDataSource DATA_SOURCE = createDataSource();

        private static HikariDataSource createDataSource() {
            HikariConfig config = new HikariConfig();

            config.setJdbcUrl("jdbc:postgresql://localhost:5432/study_platform?characterEncoding=UTF-8");
            config.setUsername("postgres");
            config.setPassword("postgres");
            config.setDriverClassName("org.postgresql.Driver");

            return new HikariDataSource(config);
        }
    }

    public static DataSource getDataSource(){
        return DataSourceHolder.DATA_SOURCE;
    }

    public static void close(){
        HikariDataSource dataSource = DataSourceHolder.DATA_SOURCE;
        if (dataSource != null && !dataSource.isClosed()){
            dataSource.close();
        }
    }

}
