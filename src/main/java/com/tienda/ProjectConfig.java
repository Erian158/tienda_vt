package com.tienda;
import java.util.Locale;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.i18n.*;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.templatemode.TemplateMode;
@Configuration
public class ProjectConfig implements WebMvcConfigurer {
 @Override public void addViewControllers(ViewControllerRegistry r){
  r.addViewController("/ejemplo2").setViewName("ejemplo2");
  r.addViewController("/multimedia").setViewName("multimedia");
  r.addViewController("/iframes").setViewName("iframes");
  r.addViewController("/login").setViewName("login");
  r.addViewController("/acceso_denegado").setViewName("acceso_denegado");
 }
 @Bean public SpringResourceTemplateResolver templateResolver_0(){var r=new SpringResourceTemplateResolver();r.setPrefix("classpath:/templates/");r.setSuffix(".html");r.setTemplateMode(TemplateMode.HTML);r.setOrder(0);r.setCheckExistence(true);return r;}
 @Bean public LocaleResolver localeResolver(){var r=new SessionLocaleResolver();r.setDefaultLocale(Locale.getDefault());return r;}
 @Bean public LocaleChangeInterceptor localeChangeInterceptor(){var i=new LocaleChangeInterceptor();i.setParamName("lang");return i;}
 @Override public void addInterceptors(InterceptorRegistry r){r.addInterceptor(localeChangeInterceptor());}
 @Override public void addResourceHandlers(ResourceHandlerRegistry r){r.addResourceHandler("/uploads/**").addResourceLocations("file:uploads/");}
 @Bean("messageSource") public MessageSource messageSource(){var m=new ResourceBundleMessageSource();m.setBasename("messages");m.setDefaultEncoding("UTF-8");return m;}
}