package com.exercicios.exercicio.service;

import com.exercicios.exercicio.model.ProdutoModel;
import com.exercicios.exercicio.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    ProdutoRepository produtoRepository;

    public ProdutoModel criarProduto(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }

    public void deleteById(Long id){
        produtoRepository.deleteById(id);
    }

    public ProdutoModel findById(Long id){
        return produtoRepository.findById(id).get();
    }

    public List<ProdutoModel> findAll(){
        return produtoRepository.findAll();
    }
}
