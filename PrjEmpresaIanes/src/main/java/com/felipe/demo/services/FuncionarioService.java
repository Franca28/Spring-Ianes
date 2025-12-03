package com.felipe.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.felipe.demo.entities.Funcionario;
import com.felipe.demo.repositories.FuncionarioRepository;

@Service
public class FuncionarioService {
	
	private final FuncionarioRepository funcionarioRepository;
	
	public FuncionarioService(FuncionarioRepository funcionarioRepository) {
		this.funcionarioRepository = funcionarioRepository;
	}
	
	public Funcionario salvarFuncionario(Funcionario funcionario) {
		return funcionarioRepository.save(funcionario);
	}
	
	public Funcionario getByIdFuncionario(Long idFunc) {
		return funcionarioRepository.findById(idFunc).orElse(null);
	}
	
	public List<Funcionario> getAllFuncionario() {
		return funcionarioRepository.findAll();
	}
}
