package com.petersonsantos9k.libraryapi;

import com.petersonsantos9k.libraryapi.model.Autor;
import com.petersonsantos9k.libraryapi.model.GeneroLivro;
import com.petersonsantos9k.libraryapi.model.Livro;
import com.petersonsantos9k.libraryapi.repository.AutorRepository;
import com.petersonsantos9k.libraryapi.repository.LivroRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@SpringBootApplication
public class Application {

	static void main(String[] args) {
	    SpringApplication.run(Application.class, args);

        IO.println(UUID.randomUUID());


	}


}
