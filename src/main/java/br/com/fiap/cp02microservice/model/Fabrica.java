package br.com.fiap.cp02microservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fabrica")
public class Fabrica {
    @Id
    private Long id;
    @Column(name = "nome_fabrica", length = 100, nullable = false, columnDefinition = "char(100)")
    private String nome;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
}
