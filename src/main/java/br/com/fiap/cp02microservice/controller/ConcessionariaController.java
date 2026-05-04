package br.com.fiap.cp02microservice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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

import br.com.fiap.cp02microservice.model.Concessionaria;
import br.com.fiap.cp02microservice.repository.ConcessionariaRepository;

@RestController
@RequestMapping("api/${api.version}/concessionaria")
public class ConcessionariaController {

    @Autowired
    private ConcessionariaRepository repository;

    @PostMapping
    public ResponseEntity<Concessionaria> create(@RequestBody Concessionaria concessionaria) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(concessionaria));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Concessionaria> findById(@PathVariable Long id) {
        return repository
                .findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Concessionaria>> findAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Concessionaria> update(@PathVariable Long id,
            @RequestBody Concessionaria concessionaria) {

        Optional<Concessionaria> optConcessionaria = repository.findById(id);

        if (optConcessionaria.isPresent()) {
            concessionaria.setId(id);
            Concessionaria concessionariaAlterado = repository.save(concessionaria);
            return ResponseEntity.ok(concessionariaAlterado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
