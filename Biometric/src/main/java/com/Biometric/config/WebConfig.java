package com.Biometric.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Ánh xạ URL /uploads/** vào thư mục vật lý D:/storage/
        registry.addResourceHandler("/api/biometric/uploads/**")
                .addResourceLocations("file:///D:/data/");
    }
}