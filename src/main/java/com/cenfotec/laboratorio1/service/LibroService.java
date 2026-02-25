package com.cenfotec.laboratorio1.service;

import com.cenfotec.laboratorio1.models.Libro;
import com.cenfotec.laboratorio1.repository.LibroRepository;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public ResponseEntity<?> getAllLibros() {
        List<Libro> libros = libroRepository.findAll();

        return ResponseEntity.ok(libros);
    }

    public ResponseEntity<?> getLibroById(Long id) {
        Libro libro = libroRepository.findById(id).orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        return ResponseEntity.ok(libro);
    }

    public ResponseEntity<?> getLibroByTitulo(String titulo) {
        List<Libro> libros = libroRepository.findByTituloContainingIgnoreCase(titulo);
        if (libros.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontraron libros con ese título");
        }

        return ResponseEntity.ok(libros);
    }

    public ResponseEntity<?> crearLibro(Libro libro) {
        if (libroRepository.findByIsbn(libro.getIsbn()).isPresent()) {
            return  ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe un libro con ese ISBN");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(libroRepository.save(libro));
    }

    public ResponseEntity<?> actualizarLibro(Long id, Libro libro) {
        Optional<Libro> libroExistente = libroRepository.findById(id);

        if (libroExistente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro con ID " + id + " no se encontró");
        }

        Libro libroActualizado = libroExistente.get();
        libroActualizado.setTitulo(libro.getTitulo());
        libroActualizado.setAutor(libro.getAutor());
        libroActualizado.setIsbn(libro.getIsbn());
        libroActualizado.setCantidadDisponible(libro.getCantidadDisponible());
        libroActualizado.setCategoria(libro.getCategoria());

        Libro libroGuardado = libroRepository.save(libroActualizado);

        return ResponseEntity.ok(libroGuardado);
    }

    public ResponseEntity<?> actualizarCantidadDisponible(Long id, Integer cantidad) {
        Optional<Libro> libroExistente = libroRepository.findById(id);

        if (libroExistente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro con ID " + id + " no se encontró");
        }

        Libro libro = libroExistente.get();
        libro.setCantidadDisponible(cantidad);
        libroRepository.save(libro);

        return ResponseEntity.ok(libro);
    }
}
