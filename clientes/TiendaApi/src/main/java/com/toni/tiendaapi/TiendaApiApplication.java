package com.toni.tiendaapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class TiendaApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TiendaApiApplication.class, args);
    }

}
