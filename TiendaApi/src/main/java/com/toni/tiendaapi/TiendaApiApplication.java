package com.toni.tiendaapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableCaching
@EnableMongoAuditing
@EnableJpaAuditing
public class TiendaApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TiendaApiApplication.class, args);
    }

}
