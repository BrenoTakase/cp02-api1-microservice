package br.com.fiap.cp02microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.fiap.cp02microservice.model.Fabrica;

@Repository
public interface FabricaRepository extends JpaRepository<Fabrica, Long> {

}
