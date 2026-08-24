package com.employee.management.config;


import com.employee.management.interceptors.AuthInterceptor;
import com.employee.management.interceptors.LoggingInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class InterceptorConfig implements WebMvcConfigurer {
    private final LoggingInterceptor loggingInterceptor;
    private final AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/user/**", "/admin/**", "/hr/**")
                .excludePathPatterns("/public/**","/auth/**")
                .order(2);

        registry.addInterceptor(loggingInterceptor)
                .order(1);
    }
}
