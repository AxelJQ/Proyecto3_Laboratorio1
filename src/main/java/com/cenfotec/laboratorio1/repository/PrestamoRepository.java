package com.cenfotec.laboratorio1.repository;

import com.cenfotec.laboratorio1.models.Prestamo;
import com.cenfotec.laboratorio1.models.enums.EstadoEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findByUsuario_CedulaAndEstado(String cedula, EstadoEnum estado);

    List<Prestamo> findByLibro_IdAndEstado(Long libroId, EstadoEnum estado);

    Long countByUsuario_CedulaAndEstado(String cedula, EstadoEnum estado);
}
