package com.ambed.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ambed Configuration Management System Application
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@SpringBootApplication
@MapperScan("com.ambed.config.mapper")
public class AmbedConfigApplication {

    public static void main(String[] args) {
        SpringApplication.run(AmbedConfigApplication.class, args);
    }
}
