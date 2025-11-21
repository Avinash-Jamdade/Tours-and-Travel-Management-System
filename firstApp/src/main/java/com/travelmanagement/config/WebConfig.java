package com.travelmanagement.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new SessionInterceptor())
                .addPathPatterns("/**")
                .excludePathPatterns("/login", "/", "/logout", "/resources/**", "/static/**", "/css/**", "/js/**", "/images/**");
    }

    // If you want to use prefix/suffix mapping (optional because we used full JSP path):
    // @Override
    // public void configureViewResolvers(ViewResolverRegistry registry) {
    //     registry.jsp("/WEB-INF/views/", ".jsp");
    // }
}