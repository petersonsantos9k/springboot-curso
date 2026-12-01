package com.petersonsantos9k.libraryapi.service;

import com.petersonsantos9k.libraryapi.model.Autor;
import com.petersonsantos9k.libraryapi.model.GeneroLivro;
import com.petersonsantos9k.libraryapi.model.Livro;
import com.petersonsantos9k.libraryapi.repository.AutorRepository;
import com.petersonsantos9k.libraryapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class TransacaoService {

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;


    @Transactional
    public void salvarLivroComFoto(){

    }

    @Transactional
    public void atualizacaoSemAtualizar(){

        var livro = livroRepository.findById(UUID.fromString("3e785138-51d3-44f7-a80f-874c00c91d76"))
                .orElse(null);

        livro.setDataPublicacao(LocalDate.of(2024, 6, 1));
    }

    @Transactional
    public void executar(){

        Autor autor = new Autor();
        autor.setNome("Test Peterson");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1950, 1, 31));
        autorRepository.save(autor);

        Livro livro = new Livro();
        livro.setIsbn("90887-54874");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.CIENCIA);
        livro.setTitulo("Clean code");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));
        livro.setAutor(autor);
        livroRepository.save(livro);

        if(autor.getNome().equals("Test Peterson")){
            throw  new RuntimeException("Rollback!");
        }
    }



}
