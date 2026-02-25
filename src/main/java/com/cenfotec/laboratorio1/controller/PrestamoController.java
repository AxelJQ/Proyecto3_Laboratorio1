package com.cenfotec.laboratorio1.controller;

import com.cenfotec.laboratorio1.DTO.PrestamoRequestDTO;
import com.cenfotec.laboratorio1.models.Prestamo;
import com.cenfotec.laboratorio1.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {
    @Autowired
    private PrestamoService prestamoService;

    @GetMapping("/usuario/{cedula}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<?> getPrestamosActivosByCedula(@PathVariable String cedula) {
        return prestamoService.getPrestamosActivosByCedula(cedula);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> crearPrestamo(@RequestBody PrestamoRequestDTO prestamoRequest) {
        return prestamoService.crearPrestamo(prestamoRequest);
    }

    @PatchMapping("/{id}/devolver")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<?> registrarDevolucion(@PathVariable Long id) {
        return prestamoService.registrarDevolucion(id);
    }
}
