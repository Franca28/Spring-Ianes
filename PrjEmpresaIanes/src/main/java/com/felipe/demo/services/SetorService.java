package com.felipe.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.felipe.demo.entities.Setor;
import com.felipe.demo.repositories.SetorRepository;

@Service
public class SetorService {
	
private final SetorRepository setorRepository;
	
	public SetorService(SetorRepository setorRepository) {
		this.setorRepository = setorRepository;
	}
	
	public Setor salvarSetor(Setor setor) {
		return setorRepository.save(setor);
	}
	
	public Setor getByIdSetor(Long idSetor) {
		return setorRepository.findById(idSetor).orElse(null);
	}
	
	public List<Setor> getAllSetor() {
		return setorRepository.findAll();
	}
}
