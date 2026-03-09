package com.deloitte.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.deloitte.interceptor.AuthInterceptor;

@Configuration
@EnableWebMvc //activates spring mvc
@ComponentScan(basePackages = "com.deloitte")//tells spring to scan all packages for controller, service and repository
public class WebMvcConfig implements WebMvcConfigurer {

    @Bean
    public ViewResolver viewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".jsp");
        return resolver;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/resources/**")
                .addResourceLocations("/resources/");
    }

    /**
     * REGISTER AUTH INTERCEPTOR
     * This intercepts requests and checks authentication before allowing access
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new AuthInterceptor())
                .addPathPatterns(
                    "/booking/**",      // Protect all booking routes
                    "/user/**",         // Protect user dashboard
                    "/admin/**"         // Protect admin routes
                )
                .excludePathPatterns(
                    "/login",           // Allow login page
                    "/signup",          // Allow signup page
                    "/logout",          // Allow logout
                    "/",                // Allow home page
                    "/flight/home",     // Allow flight search page
                    "/flight/search",   // Allow flight search results
                    "/resources/**",    // Allow static resources (CSS/JS)
                    "/error"            // Allow error page
                );
    }
}
