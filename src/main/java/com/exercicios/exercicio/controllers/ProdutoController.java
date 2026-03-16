package com.exercicios.exercicio.controllers;

import com.exercicios.exercicio.model.ProdutoModel;
import com.exercicios.exercicio.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "/produto")
public class ProdutoController {
    @Autowired
    ProdutoService produtoService;

    @PostMapping
    public ProdutoModel save(@RequestBody ProdutoModel produtoModel){
        return produtoService.criarProduto(produtoModel);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        produtoService.deleteById(id);
    }

    @GetMapping
    public List<ProdutoModel> findAll(){
        return produtoService.findAll();
    }

    @GetMapping("/{id}")
    public ProdutoModel findById(@PathVariable Long id){
        return produtoService.findById(id);
    }
}
