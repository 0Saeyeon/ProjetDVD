package com.projetdvd.config;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import org.thymeleaf.TemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

@WebListener
public class ThymeleafConfig implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        ServletContext servletContext =
                sce.getServletContext();

        /*
         * ============================
         * Configuration Thymeleaf
         * ============================
         */

        ClassLoaderTemplateResolver resolver =
                new ClassLoaderTemplateResolver();

        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setTemplateMode("HTML");
        resolver.setCharacterEncoding("UTF-8");
        resolver.setCacheable(false);

        /*
         * ============================
         * Moteur Thymeleaf
         * ============================
         */

        TemplateEngine engine =
                new TemplateEngine();

        engine.setTemplateResolver(resolver);

        /*
         * Moteur disponible
         * pour les Servlets
         */

        servletContext.setAttribute(
                "thymeleafEngine",
                engine
        );

        System.out.println(
                "Thymeleaf initialisé avec succès."
        );
    }

    @Override
    public void contextDestroyed(
            ServletContextEvent sce) {

        // Rien à fermer
    }
}