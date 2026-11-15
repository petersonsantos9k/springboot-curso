package com.petersonsantos9k.libraryapi.repository;

import com.petersonsantos9k.libraryapi.config.DatabaseConfiguration;
import com.petersonsantos9k.libraryapi.model.Autor;
import com.petersonsantos9k.libraryapi.model.GeneroLivro;
import com.petersonsantos9k.libraryapi.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@SpringBootTest
class LivroRepositoryTest {

    @Autowired
    LivroRepository livroRepository;

    @Autowired
    AutorRepository autorRepository;

    @Test
    void saveTest(){
          Livro livro = new Livro();
          livro.setIsbn("90887-54874");
          livro.setPreco(BigDecimal.valueOf(100));
          livro.setGenero(GeneroLivro.FICCAO);
          livro.setTitulo("UFO");
          livro.setDataPublicacao(LocalDate.of(1980, 1, 2));

          Autor autor = autorRepository
                  .findById(UUID.fromString("c20383b0-c151-4952-a28f-e899f24db4ca"))
                  .orElse(null);
          livro.setAutor(autor);
          livroRepository.save(livro);
    }

    @Test
    void saveCascadeTest(){

        Livro livro = new Livro();
        livro.setIsbn("90887-54874");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("UFO");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));

        Autor autor = new Autor();
        autor.setNome("Pablo");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1950, 1, 31));


        livro.setAutor(autor);
        livroRepository.save(livro);
    }



}