package org.example.ss09.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.reactive.ThymeleafReactiveViewResolver;

@Controller
@EnableWebMvc
@ComponentSca("basePackages = com.ss09")
public class AddConfig {
    @Bean
    public SpringResourceTemplateResolver templateResolver(){
        SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
        resolver.setPrefix("/WEB-INF-views/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        return resolver;
    }
    @Bean
public SpringResourceTemplateResolver templateResolver(){
    SpringResourceTemplateResolver engine = new SpringResourceTemplateResolver();
    engine.setCharacterEncoding(templateResolver());
    return engine;
    }
    @Bean
    public ThymeleafReactiveViewResolver viewResolver(){
        ThymeleafReactiveViewResolver resolver = new ThymeleafReactiveViewResolver();
        resolver.setTemplateEngine(templateResolver());
        resolver.setCharacterEncoding("UTF-8");
        return resolver;
    }
}
