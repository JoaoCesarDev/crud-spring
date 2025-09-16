package com.joaocesar.crud_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudSpringApplication.class, args);
	}

	/*@Bean
        @SuppressWarnings("unused")
	CommandLineRunner initDataBase(CursoRepository cursoRepository){
		return args -> {
			cursoRepository.deleteAll();
			for(int i=0; i<20; i++) {
			Curso c = new Curso();
			c.setNome("Angular com Spring" + i);
			c.setCategoria(Categoria.BACK_END);
			Aula a1 = new Aula();
			a1.setNome("Introdução ao Angular");
			a1.setEnderecoUrl("watch?v=example1");
			a1.setCurso(c);
			Aula a2 = new Aula();
			a2.setNome("Java com Spring");
			a2.setEnderecoUrl("watch?v=example2");
			a2.setCurso(c);
			c.getAulas().add(a1);
			c.getAulas().add(a2);
			cursoRepository.save(c);
			}
		};*/
	
}
