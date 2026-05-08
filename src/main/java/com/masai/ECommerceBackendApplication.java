package com.masai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

// 🔥 ADD THIS IMPORT
import javax.persistence.EntityManager;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;

@SpringBootApplication
public class ECommerceBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(ECommerceBackendApplication.class, args);
	}

	// 🔥 ADD THIS METHOD (IMPORTANT)
	@Bean
	public org.springframework.boot.CommandLineRunner check(EntityManager em) {
	    return args -> {
	        System.out.println("======= ENTITIES =======");
	        em.getMetamodel().getEntities()
	          .forEach(e -> System.out.println(e.getName()));
	    };
	}

	@Bean
	public OpenAPI customOpenAPI(@Value("${springdoc.version}") String appVersion) {
	   return new OpenAPI()
	    .components(new Components().addSecuritySchemes("basicScheme",
	            new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("basic")))
	    .info(new Info().title("E-Commerce Application REST API").version(appVersion)
	            .license(new License().name("Apache 2.0").url("http://springdoc.org")));
	}
}