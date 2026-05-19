package com.projetologinmariadulce.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetologinmariadulce.Entity.Login;
import com.projetologinmariadulce.Entity.Produtos;
import com.projetologinmariadulce.Service.ProdutosService;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {
	
	private final ProdutosService produtosService;
	
	
	
	public ProdutosController(ProdutosService produtosService) {
        this.produtosService = produtosService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produtos> buscarPorId(@PathVariable Long id) {
        Produtos produtos = produtosService.buscarPorId(id);
        if (produtos != null) {
            return ResponseEntity.ok(produtos);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<Produtos>> buscarTodos() {
        List<Produtos> produtos = produtosService.buscarTodos();
        return ResponseEntity.ok(produtos);
    }

    @PostMapping("/")
    public ResponseEntity<Produtos> salvar(@RequestBody Produtos produtos) {
        Produtos salvarProdutos = produtosService.salvar(produtos);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvarProdutos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produtos> alterarProdutos(@PathVariable Long id, @RequestBody Produtos produtos) {
        Produtos atualizaProdutos = produtosService.alterarProdutos(id, produtos);
        if (atualizaProdutos != null) {
            return ResponseEntity.ok(atualizaProdutos);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean apagar = produtosService.deletar(id);
        if (apagar) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}



