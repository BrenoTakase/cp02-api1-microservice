package br.com.fiap.cp02microservice.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fabricas")
public class Fabrica {
    @Id
    private Long id;
    @Column(name = "nome_fabrica", length = 100, nullable = false, columnDefinition = "char(100)")
    private String nome;

    @Column(name = "local_fabrica")
    private String local;

    @Column(name = "vendasDia_Fabrica")
    private BigDecimal vendasDia;

    @Column(name = "gerente_fabrica")
    private String gerente;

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

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public BigDecimal getVendasDia() {
        return vendasDia;
    }

    public void setVendasDia(BigDecimal vendasDia) {
        this.vendasDia = vendasDia;
    }

    public String getGerente() {
        return gerente;
    }

    public void setGerente(String gerente) {
        this.gerente = gerente;
    }

    
}
