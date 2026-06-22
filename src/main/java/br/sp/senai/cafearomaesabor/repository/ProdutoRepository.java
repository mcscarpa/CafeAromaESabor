package br.sp.senai.cafearomaesabor.repository;

import br.sp.senai.cafearomaesabor.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
