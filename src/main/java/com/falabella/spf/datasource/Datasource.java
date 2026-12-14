package com.falabella.spf.datasource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manejo de la conexión a la base de datos.
 */
@Component
public class Datasource {

    private final static Logger logger = LoggerFactory.getLogger(Datasource.class);

//    private final static String DATASOURCE_DEFAULT = "spf";

    private final Map<String, HikariDataSource> hikariDataSources = new HashMap<String, HikariDataSource>();

    private final List<String> buAliasList;
    private final Environment environment;

    @Autowired
    public Datasource(Environment environment, @Value("${import.business-unit-alias-list:tope,sope,fape,socl,tocl,facl,faco}") List<String> buAliasList) {
        this.environment = environment;
        this.buAliasList = buAliasList;
        createDatasources();
    }

    public Connection getConnection(String alias) throws Exception {
        try {
            return hikariDataSources.get(alias).getConnection();
        } catch (Exception ex) {
            logger.error(ex.getMessage(), ex);
            throw ex;
        }
    }

    private void createDatasources() {
        for (String bu : buAliasList) {
            try {
                String username = environment.getProperty(String.format("datasource.%s.spf.username", bu));
                String password = environment.getProperty(String.format("datasource.%s.spf.password", bu));
                String url = environment.getProperty(String.format("datasource.%s.spf.url", bu));
                String driver = environment.getProperty(String.format("datasource.%s.spf.driver", bu));

                if (username != null && password != null && url != null) {
                    createDatasource(username, password, url, driver, bu, "spf");
                    logger.info("datasource [{}] spf created", bu);
                } else {
                    logger.warn("no se define datasource spf para [{}] - username={}, password={}, url={}",
                            bu, username, password, url);
                }

                username = environment.getProperty(String.format("datasource.%s.srx.username", bu));
                password = environment.getProperty(String.format("datasource.%s.srx.password", bu));
                url = environment.getProperty(String.format("datasource.%s.srx.url", bu));
                if (username != null && password != null && url != null) {

                    createDatasource(username, password, url, driver, bu, "srx");
                    logger.info("datasource [{}] srx created", bu);
                } else {
                    logger.warn("no se define datasource srx para [{}] - username={}, password={}, url={}",
                            bu, username, password, url);
                }

            } catch (Exception ex) {
                logger.error("creando datasource para unidad de negocio [{}] : {}", bu, ex.getMessage());
            }
        }
    }

    private void createDatasource(String username, String password, String url, String driver, String bu, String datasource) throws SQLException {
        HikariConfig config = new HikariConfig();
        driver = driver == null || driver.length() == 0 ? "org.postgresql.Driver" : driver;
        config.setDriverClassName(driver);
        if (url == null || url.trim().isEmpty()) {
            logger.warn("Invalid URL for datasource [{}]: URL is null or empty. Username: {}, Driver: {}",
                    bu + datasource, username, driver);
            throw new SQLException("Invalid JDBC URL for " + bu + datasource + ": URL is null or empty");
        }
        logger.info("Creating datasource [{}] with URL: {} (driver: {})", bu + datasource, url, driver);
        config.setJdbcUrl(url);
        config.addDataSourceProperty("user", username);
        config.addDataSourceProperty("password", password);
        config.setPoolName("hikariPool-" + bu + datasource);
        config.setInitializationFailTimeout(60000);
        config.setValidationTimeout(10000);
        config.setConnectionTimeout(80000);
        HikariDataSource hikariDataSource = new HikariDataSource(config);
        Connection connection = hikariDataSource.getConnection();
        connection.close();
        hikariDataSources.put(bu + datasource, hikariDataSource);
    }

    public Map<String, HikariDataSource> getDatasources() {
        return hikariDataSources;
    }
}
