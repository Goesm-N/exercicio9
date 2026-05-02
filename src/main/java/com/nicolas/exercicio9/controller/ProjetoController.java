package com.nicolas.exercicio9.controller;

import com.nicolas.exercicio9.models.Projeto;
import com.nicolas.exercicio9.service.ProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Projeto")
public class ProjetoController {

    @Autowired
    private ProjetoService projetoService;

    @PostMapping
    public Projeto Criar(@RequestBody Projeto projeto){
        return projetoService.Criar(projeto);
    }

    @GetMapping
    public List<Projeto> findAll(){
        return projetoService.Listar();
    }

    @GetMapping("/{id}")
    public Projeto findById(Long id){
        return projetoService.findById(id);
    }

    @DeleteMapping("/{}id")
    public void deleteById(Long id){
        projetoService.deletar(id);
    }
}
