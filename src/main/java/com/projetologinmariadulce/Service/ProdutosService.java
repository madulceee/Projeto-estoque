package com.projetologinmariadulce.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetologinmariadulce.Entity.Produtos;
import com.projetologinmariadulce.Repository.ProdutosRepository;

@Service
public class ProdutosService {
	
	private final ProdutosRepository ProdutosRepository;

    public ProdutosService(ProdutosRepository produtosRepository) {
        this.ProdutosRepository = produtosRepository;
    }

    public List<Produtos> buscarTodos() {
        return ProdutosRepository.findAll();
    }

    public Produtos buscarPorId(Long id) {
        Optional<Produtos> item = ProdutosRepository.findById(id);
        return item.orElse(null);
    }

    public Produtos salvar(Produtos produtos) {
        return ProdutosRepository.save(produtos);
    }

    public Produtos alterarProdutos(Long id, Produtos alterarIE) {
    	Optional<Produtos> existeProdutos = ProdutosRepository.findById(id);
    	if(existeProdutos.isPresent()) {
    		Produtos produtos = existeProdutos.get();
    		BeanUtils.copyProperties(alterarIE, produtos, "id");
    		return ProdutosRepository.save(produtos);
    	}
    	return null;
    }

    public Boolean deletar(Long id) {
        Optional<Produtos> item = ProdutosRepository.findById(id);

        if (item.isPresent()) {
        	ProdutosRepository.deleteById(id);
            return true;
        }

        return false;
    }
   
    

}


