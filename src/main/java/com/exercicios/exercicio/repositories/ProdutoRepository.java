package com.exercicios.exercicio.repositories;

import com.exercicios.exercicio.model.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {

}
