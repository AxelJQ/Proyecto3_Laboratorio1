package com.cenfotec.laboratorio1.models;

import com.cenfotec.laboratorio1.models.enums.CategoriaEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Table(name = "libro")
@Entity
@Getter
@Setter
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
