package com.example.produto.services;

import com.example.produto.models.ProdutoModel;
import com.example.produto.repositories.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.beans.Transient;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    //save
    @Transactional
    public ProdutoModel save(ProdutoModel produto) {
        return repository.save(produto);
    }

    //get all
    public List<ProdutoModel> findAll() {
        return repository.findAll();
    }

    //get id
    public Optional<ProdutoModel> findById(Long id) {
        return repository.findById(id);
    }

    //delete
    @Transactional
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
