package com.felipe.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.felipe.demo.entities.Setor;
import com.felipe.demo.services.SetorService;

@RestController
@RequestMapping("/setor")
public class SetorController {
		
	private final SetorService setorService;

	public SetorController(SetorService setorService) {
		this.setorService = setorService;
	}
	
	@PostMapping
	public Setor criarSetor(@RequestBody Setor setor) {
		return setorService.salvarSetor(setor);
	}
	
	@GetMapping("/{id}")
	public Setor buscarPorIdSetor(@PathVariable Long id) {
		return setorService.getByIdSetor(id);
	}
	
	@GetMapping
	public List<Setor> buscarTodosSetor() {
		return setorService.getAllSetor();
	}
}
