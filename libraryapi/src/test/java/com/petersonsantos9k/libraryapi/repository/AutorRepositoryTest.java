package com.petersonsantos9k.libraryapi.repository;

import com.petersonsantos9k.libraryapi.model.Autor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.classfile.Opcode;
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

    @Test
    public void saveTest() {
        Autor autor = new Autor();
        autor.setNome("Joao");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1950, 1, 31));

        var autorSave = repository.save(autor);
        IO.println(autorSave);
    }

    @Test
    public void updateTest(){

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
    public void listTest(){
        List<Autor> list = new ArrayList<>();
        list.forEach(System.out::println);
    }

    @Test
    public void countTest(){
        IO.println("Contagem de autores: " + repository.count());
    }

    @Test
    public void deleteByIdTest(){
        var id = UUID.fromString("df9ff66e-523b-4ea5-8cb3-f77b187e1b79");
        repository.deleteById(id);
    }

    @Test
    public void deleteTest(){
        var id = UUID.fromString("ff9f9f34-2f44-4b05-a6df-53ee3b5480cb");
        repository.findById(id).ifPresent(obj -> repository.delete(obj));
    }
}