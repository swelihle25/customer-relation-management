package com.lihle.springular;

import com.lihle.springular.config.PersistenceConfig;
import com.lihle.springular.config.WebConfig;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;

public class Main {

    public static void main(String[] args) throws LifecycleException {
        // Create Tomcat instance
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8082);
        tomcat.getConnector(); // Trigger creation of default connector

        // Create context
        String contextPath = "";
        String docBase = new File(".").getAbsolutePath();
        Context context = tomcat.addContext(contextPath, docBase);

        // Create Spring application context
        AnnotationConfigWebApplicationContext springContext = new AnnotationConfigWebApplicationContext();
        springContext.register(WebConfig.class, PersistenceConfig.class);

        // Create DispatcherServlet with Spring context
        DispatcherServlet dispatcherServlet = new DispatcherServlet(springContext);

        // Add servlet to Tomcat
        String servletName = "dispatcher";
        Tomcat.addServlet(context, servletName, dispatcherServlet);
        context.addServletMappingDecoded("/", servletName);

        // Start Tomcat
        tomcat.start();

        System.out.println("========================================");
        System.out.println("Application started successfully!");
        System.out.println("========================================");
        System.out.println("Server running at: http://localhost:8080");
        System.out.println("Health check: http://localhost:8080/api/health");
        System.out.println("Users API: http://localhost:8080/api/users");
        System.out.println("========================================");
        System.out.println("Press CTRL+C to stop the server");
        System.out.println("========================================");

        tomcat.getServer().await();
    }
}