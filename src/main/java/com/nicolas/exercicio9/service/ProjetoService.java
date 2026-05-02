package com.nicolas.exercicio9.service;

import com.nicolas.exercicio9.models.Projeto;
import com.nicolas.exercicio9.repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository projetoRepository;

    public Projeto Criar(Projeto projeto) {
        return projetoRepository.save(projeto);
    }

    public List<Projeto> Listar() {
        return projetoRepository.findAll();
    }

    public Projeto findById(Long id) {
        return projetoRepository.findById(id).orElse(null);
    }

    public void  deletar(Long id) {
        projetoRepository.deleteById(id);
    }


}
