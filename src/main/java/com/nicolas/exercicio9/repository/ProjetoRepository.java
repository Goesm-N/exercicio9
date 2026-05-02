package com.nicolas.exercicio9.repository;

import com.nicolas.exercicio9.models.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}
