package br.sp.senai.cafearomaesabor.repository;

import br.sp.senai.cafearomaesabor.model.Estoque;
import br.sp.senai.cafearomaesabor.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
    Optional<Estoque> findByProduto(Produto produto);
}
