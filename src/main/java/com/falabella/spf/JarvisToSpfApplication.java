package com.falabella.spf;

import com.falabella.spf.logger.LoggerService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JarvisToSpfApplication {

    private final static LoggerService loggerService = new LoggerService();

    private final static String VERSION = "0.0.1";

    public static void main(String[] args) {
        SpringApplication.run(JarvisToSpfApplication.class, args);
        loggerService.logInfo(String.format("Jarvis Pangui Transformer Started. Version %s", VERSION));
    }
}
