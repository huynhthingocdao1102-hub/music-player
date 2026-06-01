package com.example.musicplayer.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

public class WebAppInitializer
        implements WebApplicationInitializer {

    @Override
    public void onStartup(
            jakarta.servlet.ServletContext servletContext)
            throws jakarta.servlet.ServletException {

        AnnotationConfigWebApplicationContext context =
                new AnnotationConfigWebApplicationContext();

        context.register(
                AppConfig.class,
                WebConfig.class);

        DispatcherServlet dispatcherServlet =
                new DispatcherServlet(context);

        ServletRegistration.Dynamic servlet =
                servletContext.addServlet(
                        "dispatcher",
                        dispatcherServlet);

        servlet.setLoadOnStartup(1);

        servlet.addMapping("/");

        MultipartConfigElement multipartConfig =
                new MultipartConfigElement(
                        System.getProperty("java.io.tmpdir"));

        servlet.setMultipartConfig(
                multipartConfig);
    }
}