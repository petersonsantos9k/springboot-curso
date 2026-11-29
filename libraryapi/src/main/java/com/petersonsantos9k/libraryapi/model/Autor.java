package com.petersonsantos9k.libraryapi.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "autor", schema = "public")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "livros")
public class Autor {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nome",nullable = false, length = 100)
    private String nome;

    @Column(name="data_nascimento", nullable = false)
    private LocalDate dataNascimento;

    @Column(name = "nacionalidade", nullable = false, length = 50)
    private String nacionalidade;

    @OneToMany(
            mappedBy = "autor",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY

    )

    private List<Livro> livros = new ArrayList<>();

}
