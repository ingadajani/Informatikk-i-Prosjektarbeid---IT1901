package com.restserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.json.AppPersistence;

@SpringBootApplication
public class RestserverApplication {

  @Bean
  public SimpleModule objectMapperModule() {
    return AppPersistence.createJacksonModule();
  }

  public static void main(String[] args) {
    SpringApplication.run(RestserverApplication.class, args);
  }

}
