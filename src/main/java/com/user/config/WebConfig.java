package com.user.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String rootPath = System.getProperty("user.dir");

        Path parentPath = Paths.get(rootPath).getParent();

        registry
                .addResourceHandler("/uploads/**")
                // .addResourceLocations("file:D:/work/test/abm/uploads/")
                .addResourceLocations("file:" + parentPath + "/uploads/");
    }
}