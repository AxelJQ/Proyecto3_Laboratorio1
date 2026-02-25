package com.cenfotec.laboratorio1.repository;

import com.cenfotec.laboratorio1.models.Libro;
import com.cenfotec.laboratorio1.models.enums.CategoriaEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByCategoria(CategoriaEnum categoria);

    List<Libro> findByTituloContainingIgnoreCase(String titulo);

    Optional<Libro> findByIsbn(String isbn);

    Long id(Long id);
}
