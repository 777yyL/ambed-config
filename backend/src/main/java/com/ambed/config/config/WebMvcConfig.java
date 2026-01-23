package com.ambed.config.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

import java.io.IOException;

/**
 * Web MVC配置
 * 用于支持SPA单页应用路由
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 静态资源处理：所有非API的请求都转发到index.html
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/")
                .resourceChain(true)
                .addResolver(new PathResourceResolver() {
                    @Override
                    protected Resource getResource(String resourcePath, Resource location) throws IOException {
                        Resource resource = location.createRelative(resourcePath);

                        // 如果资源存在且可读，直接返回
                        if (resource.exists() && resource.isReadable()) {
                            return resource;
                        }

                        // 否则返回index.html（支持SPA路由）
                        return new ClassPathResource("/static/index.html");
                    }
                });
    }
}
