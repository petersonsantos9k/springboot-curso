package com.petersonsantos9k.libraryapi.repository;

import com.petersonsantos9k.libraryapi.model.Autor;
import com.petersonsantos9k.libraryapi.model.GeneroLivro;
import com.petersonsantos9k.libraryapi.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.lang.classfile.Opcode;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AutorRepositoryTest {

    @Autowired
    AutorRepository repository;

    @Autowired
    LivroRepository livroRepository;

    @Test
    void saveTest() {
        Autor autor = new Autor();
        autor.setNome("Joao");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1950, 1, 31));

        var autorSave = repository.save(autor);
        IO.println(autorSave);
    }

    @Test
    void updateTest(){

        var uuid = UUID.fromString("df9ff66e-523b-4ea5-8cb3-f77b187e1b79");

        Optional<Autor> possibleAutor =  repository.findById(uuid);

        possibleAutor.ifPresent(autor -> {
            IO.println("Data of Author: ");
            IO.println(autor);
            autor.setDataNascimento(LocalDate.of(1960, 1, 30));
            repository.save(autor);
        });
    }

    @Test
    void listTest(){
        List<Autor> list = new ArrayList<>();
        list.forEach(System.out::println);
    }

    @Test
    void countTest(){
        IO.println("Contagem de autores: " + repository.count());
    }

    @Test
    void deleteByIdTest(){
        var id = UUID.fromString("df9ff66e-523b-4ea5-8cb3-f77b187e1b79");
        repository.deleteById(id);
    }

    @Test
    void deleteTest(){
        var id = UUID.fromString("ff9f9f34-2f44-4b05-a6df-53ee3b5480cb");
        repository.findById(id).ifPresent(obj -> repository.delete(obj));
    }

    @Test
    void saveAuthorAndBookTest(){
        Autor autor = new Autor();
        autor.setNome("Antonio");
        autor.setNacionalidade("Americana");
        autor.setDataNascimento(LocalDate.of(1970, 8 ,5));

        Livro livro = new Livro();
        livro.setIsbn("20887-54874");
        livro.setPreco(BigDecimal.valueOf(204));
        livro.setGenero(GeneroLivro.MISTERIO);
        livro.setTitulo("O roubo da casa assombrada");
        livro.setDataPublicacao(LocalDate.of(1999, 1, 2));
        livro.setAutor(autor);

        Livro livro2 = new Livro();
        livro2.setIsbn("99999-54874");
        livro2.setPreco(BigDecimal.valueOf(650));
        livro2.setGenero(GeneroLivro.MISTERIO);
        livro2.setTitulo("O roubo da casa assombrada 2");
        livro2.setDataPublicacao(LocalDate.of(2000, 1, 2));
        livro2.setAutor(autor);

        autor.getLivros().add(livro);
        autor.getLivros().add(livro2);

        repository.save(autor);
        // com cascade all no author não seria necessário chamar o repository do livro.
        livroRepository.saveAll(autor.getLivros());
    }

    @Test
    void listBooksByAuthorTest(){
       var id = UUID.fromString("aade4355-f34b-44ec-8fd2-d9f5c7927dba");
       var autor = repository.findById(id).get();

        List<Livro> list = livroRepository.findByAutor(autor);
        autor.setLivros(list);

        autor.getLivros().forEach(System.out::println);
    }
}