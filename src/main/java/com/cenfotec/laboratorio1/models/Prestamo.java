package com.cenfotec.laboratorio1.models;

import com.cenfotec.laboratorio1.models.enums.EstadoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Table(name = "prestamo")
@Entity
@Getter
@Setter
public class Prestamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaPrestamo;

    @Column(nullable = true)
    private LocalDate fechaDevolucion;

    @Enumerated(EnumType.STRING)
    private EstadoEnum estado;

    @ManyToOne
    @JoinColumn(name = "libro_id", nullable = false)
    private Libro libro;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
}
