package org.lablink.integration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class LabLinkIntegrationApplication {

    public static void main(String[] args) {
        SpringApplication.run(LabLinkIntegrationApplication.class, args);
    }

}
