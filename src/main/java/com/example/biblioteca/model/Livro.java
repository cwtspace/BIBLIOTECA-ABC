package com.example.biblioteca.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "livros_tb")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String issn;
    private String titulo;
    private String sinopse;
    private Integer ano;
    private Integer numeroPaginas;
}
