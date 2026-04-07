package com.example.produto.controllers;

import com.example.produto.models.ProdutoModel;
import com.example.produto.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    //POST
    @PostMapping
    public ResponseEntity<ProdutoModel> save(@RequestBody ProdutoModel produto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(produto));
    }

    //GET ALL
    @GetMapping
    public ResponseEntity<List<ProdutoModel>>  findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    //GET ID
    @GetMapping("/{id}")
    public ResponseEntity<Object> getById(@PathVariable Long id) {
        Optional<ProdutoModel> produto = service.findById(id);

        if(produto.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado");
        }

        return ResponseEntity.ok().body(service.findById(id));
    }

    //PUT
    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@RequestBody ProdutoModel produtoNovo, @PathVariable Long id) {
        Optional<ProdutoModel> produto = service.findById(id);

        if(produto.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Impossivel realizar update: produto não encontrado");
        }

        ProdutoModel produtoExistente = produto.get();

        produtoExistente.setNome(produtoNovo.getNome());
        produtoExistente.setPreco(produtoNovo.getPreco());
        produtoExistente.setDescricao(produtoNovo.getDescricao());
        produtoExistente.setStatus(produtoNovo.getStatus());

        return ResponseEntity.ok().body(service.save(produtoExistente));
    }

    //DELET
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        Optional<ProdutoModel> produto = service.findById(id);

        if(produto.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Impossivel deletar: produto não encontrado");
        }

        service.deleteById(id);
        return ResponseEntity.ok().body("Produto deletado com sucesso");
    }
}
