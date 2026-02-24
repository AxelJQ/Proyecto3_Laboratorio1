package com.cenfotec.laboratorio1.models;

import com.cenfotec.laboratorio1.models.enums.CategoriaEnum;
import jakarta.persistence.*;

@Table(name = "libro")
@Entity
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String autor;

    @Column(unique = true, nullable = false)
    private String isbn;

    private Integer cantidadDisponible;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CategoriaEnum categoria;
}
