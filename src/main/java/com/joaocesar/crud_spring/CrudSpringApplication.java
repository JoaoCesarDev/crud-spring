package com.joaocesar.crud_spring;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.joaocesar.crud_spring.model.Curso;
import com.joaocesar.crud_spring.repository.CursoRepository;

@SpringBootApplication
public class CrudSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudSpringApplication.class, args);
	}

	@Bean
        @SuppressWarnings("unused")
	CommandLineRunner initDataBase(CursoRepository cursoRepository){
		return args -> {
			cursoRepository.deleteAll();
			Curso c = new Curso();
			c.setNome("Angular com Spring");
			c.setCategoria("Front-End");
			cursoRepository.save(c);
		};
	}
}
