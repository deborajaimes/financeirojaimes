package com.jaimes.financeiro;

import com.jaimes.financeiro.model.Usuario;
import com.jaimes.financeiro.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FinanceiroApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinanceiroApplication.class, args);
	}

	@Bean
	CommandLineRunner init(UsuarioRepository usuarioRepository) {
		return args -> {
			Usuario usuario = new Usuario();
			usuario.setNome("Débora Jaimes");
			usuario.setEmail("deb@example.com");
			usuarioRepository.save(usuario);

			usuarioRepository.findAll().forEach(u ->
					System.out.println("Usuário: " + u.getNome() + " | " + u.getEmail())
			);
		};
	}
}