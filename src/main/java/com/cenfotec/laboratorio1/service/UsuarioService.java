package com.cenfotec.laboratorio1.service;

import com.cenfotec.laboratorio1.models.Usuario;
import com.cenfotec.laboratorio1.models.enums.RolEnum;
import com.cenfotec.laboratorio1.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public ResponseEntity<?> getUsuarios() {
        List<Usuario> usuarios = usuarioRepository.findAll();

        return ResponseEntity.ok(usuarios);
    }

    public ResponseEntity<?> registrarUsuario(Usuario usuario) {
        if (usuarioRepository.findByCedula(usuario.getCedula()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe un usuario registrado con esa cédula");
        }

        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe un usuario registrado con ese correo");
        }

        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioRepository.save(usuario));
    }

    public void crearAdminInicial() {
        if (usuarioRepository.findByCedula("0000000000").isEmpty()) {
            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setCedula("0000000000");
            admin.setEmail("admin@biblioteca.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRol(RolEnum.ADMIN);

            usuarioRepository.save(admin);
        }
    }
}
