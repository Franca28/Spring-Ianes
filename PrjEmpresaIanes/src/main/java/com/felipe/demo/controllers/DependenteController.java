package com.felipe.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.felipe.demo.entities.Dependente;
import com.felipe.demo.services.DependenteService;

@RestController
@RequestMapping("/dependente")
public class DependenteController {
	
	private final DependenteService dependenteService;

	public DependenteController(DependenteService dependenteService) {
		this.dependenteService = dependenteService;
	}
	
	@GetMapping("/home")
	public String paginaInicial() {
		return "index"; // Nome do seu arquivo HTML(sem a extensão)
	}
	
	@PostMapping
	public Dependente criarDependente(@RequestBody Dependente dependente) {
		return dependenteService.salvarDependente(dependente);
	}
	
	@GetMapping("/{id}")
	public Dependente buscarPorIdDependente(@PathVariable Long id) {
		return dependenteService.getByIdDependente(id);
	}
	
	@GetMapping
	public List<Dependente> buscarTodosDependente() {
		return dependenteService.getAllDependente();
	}
	
	@DeleteMapping("/{id}")
	public void deletarDependentePorId(@PathVariable Long id) {
		dependenteService.deleteByIdDependente(id);
	}
}
