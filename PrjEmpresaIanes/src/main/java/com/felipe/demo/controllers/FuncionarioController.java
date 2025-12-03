package com.felipe.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.felipe.demo.entities.Funcionario;
import com.felipe.demo.services.FuncionarioService;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {
	
	private final FuncionarioService funcionarioService;

	public FuncionarioController(FuncionarioService funcionarioService) {
		this.funcionarioService = funcionarioService;
	}
	
	@PostMapping
	public Funcionario criarFuncionario(@RequestBody Funcionario funcionario) {
		return funcionarioService.salvarFuncionario(funcionario);
	}
	
	@GetMapping("/{id}")
	public Funcionario buscarPorIdFuncionario(@PathVariable Long id) {
		return funcionarioService.getByIdFuncionario(id);
	}
	
	@GetMapping
	public List<Funcionario> buscarTodosFuncionario() {
		return funcionarioService.getAllFuncionario();
	}
}
