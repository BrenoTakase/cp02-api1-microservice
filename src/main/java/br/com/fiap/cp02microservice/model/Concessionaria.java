package br.com.fiap.cp02microservice.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "concessionarias")
public class Concessionaria {

    @Id
    private Long id;

    @Column(name = "nome_concessionaria", length = 100, nullable = false, columnDefinition = "char(100)")
    private String nome;

    @Column(name = "preco_concessionaria", precision = 10, scale = 2, nullable = false)
    private BigDecimal preco;

    @Column(name = "melhorVendedor_concessionaria")
    private String melhorVendedor;

    @Column(name = "carroMaisVendido_concessionaria")
    private String carroMaisVendido;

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

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public String getMelhorVendedor() {
        return melhorVendedor;
    }

    public void setMelhorVendedor(String melhorVendedor) {
        this.melhorVendedor = melhorVendedor;
    }

    public String getCarroMaisVendido() {
        return carroMaisVendido;
    }

    public void setCarroMaisVendido(String carroMaisVendido) {
        this.carroMaisVendido = carroMaisVendido;
    }

    
}
