package com.example.springboot.generator;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
/**
 * 功能：
 * 作者：邵文博
 * 日期：2023/11/12 15:48
 */

//想在vue前端直接请求http:
//localhost:9090/static/img/%E9%98%BF%E8%81%94%E9%85%8B.jpg这个连接资源却报错Access to
// image at 'http://localhost:9090/static/img/%E9%98%BF%E8%81%94%E9%85%8B.jpg' from origin 'http://localhost:8080'
// has been blocked by CORS policy: No 'Access-Control-Allow-Origin' header is present on the requested resource.
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/static/*/**")
                .allowedOrigins("http://localhost:8080")
                .allowedMethods("GET");
    }
}
