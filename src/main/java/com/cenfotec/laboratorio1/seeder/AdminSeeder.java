package com.cenfotec.laboratorio1.seeder;

import com.cenfotec.laboratorio1.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSeeder implements CommandLineRunner {
    @Autowired
    private UsuarioService usuarioService;

    @Override
    public void run(String... args) {
        usuarioService.crearAdminInicial();
    }
}
