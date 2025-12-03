package com.felipe.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.felipe.demo.entities.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{

}
