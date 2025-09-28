package com.jaimes.financeiro.repository;

import com.jaimes.financeiro.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Aqui você já ganha métodos prontos: save, findAll, findById, delete, etc.
}