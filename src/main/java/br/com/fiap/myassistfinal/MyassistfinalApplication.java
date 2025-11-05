package br.com.fiap.myassistfinal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {"br.com.fiap.myassistfinal.resources.repository"})
public class MyassistfinalApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyassistfinalApplication.class, args);
	}

}
