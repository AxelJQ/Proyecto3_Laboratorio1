package com.cenfotec.laboratorio1.repository;

import com.cenfotec.laboratorio1.models.Libro;
import com.cenfotec.laboratorio1.models.enums.CategoriaEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByCategoria(CategoriaEnum categoria);

    List<Libro> findByTituloContainingIgnoreCase(String titulo);
}
