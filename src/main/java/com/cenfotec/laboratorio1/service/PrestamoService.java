package com.cenfotec.laboratorio1.service;

import com.cenfotec.laboratorio1.DTO.PrestamoRequestDTO;
import com.cenfotec.laboratorio1.models.Libro;
import com.cenfotec.laboratorio1.models.Prestamo;
import com.cenfotec.laboratorio1.models.Usuario;
import com.cenfotec.laboratorio1.models.enums.EstadoEnum;
import com.cenfotec.laboratorio1.repository.LibroRepository;
import com.cenfotec.laboratorio1.repository.PrestamoRepository;
import com.cenfotec.laboratorio1.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PrestamoService {
    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public ResponseEntity<?> getPrestamosActivosByCedula(String cedula) {
        List<Prestamo> prestamos = prestamoRepository.findByUsuario_CedulaAndEstado(cedula, EstadoEnum.ACTIVO);

        return ResponseEntity.ok(prestamos);
    }

    public ResponseEntity<?> crearPrestamo(PrestamoRequestDTO prestamoRequest) {
        Optional<Usuario> usuarioOptional = usuarioRepository.findByCedula(prestamoRequest.getCedula());
        if (usuarioOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró el usuario");
        }

        Optional<Libro> libroOptional = libroRepository.findById(prestamoRequest.getId());
        if (libroOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encotró el libro");
        }

        Libro libro = libroOptional.get();
        Usuario usuario = usuarioOptional.get();

        if (libro.getCantidadDisponible() == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No hay libros de ese título disponibles");
        }

        long prestamosActivos = prestamoRepository.countByUsuario_CedulaAndEstado(prestamoRequest.getCedula(), EstadoEnum.ACTIVO);
        if (prestamosActivos >= 3) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El usuario no puede tener más de 3 prestamos activos");
        }

        libro.setCantidadDisponible(libro.getCantidadDisponible() - 1);
        libroRepository.save(libro);

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setEstado(EstadoEnum.ACTIVO);

        prestamoRepository.save(prestamo);

        return ResponseEntity.status(HttpStatus.CREATED).body(prestamo);
    }

    public ResponseEntity<?> registrarDevolucion(Long id) {
        Optional<Prestamo> prestamoOptional = prestamoRepository.findById(id);
        if (prestamoOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró el prestamo");
        }

        Prestamo prestamo = prestamoOptional.get();

        if (prestamo.getEstado() == EstadoEnum.DEVUELTO) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El prestamo ya se devolvió");
        }

        prestamo.setEstado(EstadoEnum.DEVUELTO);
        prestamo.setFechaDevolucion(LocalDate.now());

        Libro libro = prestamo.getLibro();
        libro.setCantidadDisponible(libro.getCantidadDisponible() + 1);
        libroRepository.save(libro);

        prestamoRepository.save(prestamo);

        return ResponseEntity.ok(prestamo);
    }
}
