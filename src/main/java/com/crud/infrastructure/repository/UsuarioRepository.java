package com.crud.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.infrastructure.entity.Usuario;

import jakarta.transaction.Transactional;

import java.util.Optional;


public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{

    Optional<Usuario> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}
