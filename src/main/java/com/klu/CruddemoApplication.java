package com.klu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class CruddemoApplication extends SpringBootServletInitializer {

    // This method is required for WAR deployment to external Tomcat
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(CruddemoApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(CruddemoApplication.class, args);
    }
}

