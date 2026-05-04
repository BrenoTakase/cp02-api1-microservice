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

import br.com.fiap.cp02microservice.model.Fabrica;
import br.com.fiap.cp02microservice.repository.FabricaRepository;

@RestController
@RequestMapping("api/${api.version}/fabrica")
public class FabricaController {
    
    @Autowired
    private FabricaRepository repository;

    @PostMapping
    public ResponseEntity<Fabrica> create(@RequestBody Fabrica fabrica) {         
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(fabrica));
    }

    @GetMapping("/{id}")    
    public ResponseEntity<Fabrica> findById(@PathVariable Long id) { 
        return repository
                .findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());        
    }

    @GetMapping    
    public ResponseEntity<List<Fabrica>> findAll() {        
        return ResponseEntity.ok(repository.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fabrica> update(@PathVariable Long id, 
                                @RequestBody Fabrica fabrica) {

        Optional<Fabrica> optFabrica = repository.findById(id);

        if (optFabrica.isPresent()) {
            fabrica.setId(id);
            Fabrica fabricaAlterado = repository.save(fabrica);
            return ResponseEntity.ok(fabricaAlterado);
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
