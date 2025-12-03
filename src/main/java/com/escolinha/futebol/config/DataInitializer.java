package com.escolinha.futebol.config;

import com.escolinha.futebol.model.Funcionario;
import com.escolinha.futebol.repository.FuncionarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(FuncionarioRepository funcionarioRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!funcionarioRepository.existsByEmail("admin@example.com")) {
                Funcionario admin = new Funcionario();
                admin.setNome("Admin");
                admin.setEmail("admin@example.com");
                admin.setRole("ROLE_ADMIN");  // ← alterado
                admin.setSenha(passwordEncoder.encode("1234"));

                funcionarioRepository.save(admin);
                System.out.println("Funcionário inicial criado: admin@example.com / 1234");
            }
        };
    }
}
