package com.petersonsantos9k.libraryapi.repository;

import com.petersonsantos9k.libraryapi.model.Autor;
import com.petersonsantos9k.libraryapi.model.GeneroLivro;
import com.petersonsantos9k.libraryapi.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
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
          livro.setGenero(GeneroLivro.CIENCIA);
          livro.setTitulo("Ciencias");
          livro.setDataPublicacao(LocalDate.of(1980, 1, 2));

          UUID authorId = UUID.fromString("c917ac70-aaf4-4351-97c1-2bf0fa334660");

          var findAuthor = autorRepository.findById(authorId)
                  .orElseThrow(() -> new RuntimeException("Author not found"));

          livro.setAutor(findAuthor);

          if(livro.getAutor() != null){
              livroRepository.save(livro);
          }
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

    @Test
    void updateAuthorBookTest(){

        UUID id = UUID.fromString("59457888-e8a9-478c-ba09-4677e6acd4c4");
        Livro bookUpdate = livroRepository.findById(id)
                .orElse(null);

        UUID idAutor = UUID.fromString("7e6747f4-757e-4dd9-9a4c-c58f5d87024b");
        Autor joao = autorRepository.findById(idAutor).orElse(null);

        bookUpdate.setAutor(joao);
        IO.println("Book updated: " + bookUpdate);
        IO.println("Author updated: " + joao);
        livroRepository.save(bookUpdate);
    }

    @Test
    void delete(){
        UUID id = UUID.fromString("59457888-e8a9-478c-ba09-4677e6acd4c4");
        livroRepository.deleteById(id);
    }

    @Test
    void deleteCascade(){
        UUID id = UUID.fromString("59457888-e8a9-478c-ba09-4677e6acd4c4");
        livroRepository.deleteById(id);
    }

    @Test
    @Transactional
    void findByIdTest(){
        UUID id = UUID.fromString("59457888-e8a9-478c-ba09-4677e6acd4c4");
        Livro livro = livroRepository.findById(id).orElse(null);
        IO.println("Livro:");
        IO.println(livro.getTitulo());

        IO.println("Autor:");
        IO.println(livro.getAutor().getNome());
    }

    @Test
    void findByTituloTest(){
        List<Livro> lista = livroRepository.findByTitulo("O roubo da casa assombrada");
        lista.forEach(IO::println);
    }

    @Test
    void findByIsbnTest(){
        List<Livro> lista = livroRepository.findByIsbn("20887-54874");
        lista.forEach(IO::println);
    }

    @Test
    void findByTituloAndPrecoTest(){
        var preco = BigDecimal.valueOf(204.00);
        String tituloPesquisa = "O roubo da casa assombrada";

        List<Livro> lista = livroRepository.findByTituloAndPreco(tituloPesquisa, preco);
        lista.forEach(IO::println);
    }

    @Test
    void findByTituloOrIsbnTest(){

        String isbnPesquisa = "20887-54874";
        String tituloPesquisa = "O roubo da casa assombrada";

        List<Livro> lista = livroRepository.findByTituloOrIsbnOrderByTitulo(tituloPesquisa, isbnPesquisa);
        lista.forEach(IO::println);
    }

    @Test
    void listarLivrosComQueryJPQLTest(){
        var result = livroRepository.listarTodosOrdenadoPorTituloAndPreco();
        result.forEach(IO::println);
    }

    @Test
    void listarAutoresDosLivrosTest(){
        var result = livroRepository.listarAutoresDosLivros();
        result.forEach(IO::println);
    }

    @Test
    void listarTitulosNaoRepetidosDosLivrosTest() {
        var result = livroRepository.listarNomesDiferentesLivros();
        result.forEach(IO::println);
    }

    @Test
    void listarGenerosDeLivrosAutoresBrasileirosTest() {
        var result = livroRepository.listarGenerosAutoresBrasileiros();
        result.forEach(IO::println);
    }

    @Test
    void listarPorGeneroQueryParamTest() {
        var result = livroRepository.findByGenero(GeneroLivro.MISTERIO, "preco");
        result.forEach(IO::println);
    }

    @Test
    void listarPorGeneroPositionalParamTest() {
        var result = livroRepository.findByGeneroPositionalParameters(GeneroLivro.MISTERIO, "preco");
        result.forEach(IO::println);
    }

    @Test
    void deletePorGeneroTest(){
        livroRepository.deleteByGenero(GeneroLivro.CIENCIA);
    }

    @Test
    void updateDataPublicacaoTest(){
        livroRepository.updateDataPublicacao(LocalDate.of(2000, 1, 1));
    }
}