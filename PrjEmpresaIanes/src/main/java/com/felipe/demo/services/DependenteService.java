package com.felipe.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.felipe.demo.entities.Dependente;
import com.felipe.demo.repositories.DependenteRepository;

@Service
public class DependenteService {
	
	private final DependenteRepository dependenteRepository;

	public DependenteService(DependenteRepository dependenteRepository) {
		this.dependenteRepository = dependenteRepository;
	}
	
	public Dependente salvarDependente(Dependente dependente) {
		return dependenteRepository.save(dependente);
	}
	
	public Dependente getByIdDependente(Long id) {
		return dependenteRepository.findById(id).orElse(null);
	}
	
	public List<Dependente> getAllDependente() {
		return dependenteRepository.findAll();
	}
	
	public void deleteByIdDependente(Long id) {
		dependenteRepository.deleteById(id);
	}
}
