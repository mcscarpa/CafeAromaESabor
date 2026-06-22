package br.sp.senai.cafearomaesabor.repository;

import br.sp.senai.cafearomaesabor.model.Estoque;
import br.sp.senai.cafearomaesabor.model.MovimentacaoEstoque;
import br.sp.senai.cafearomaesabor.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoque, Long> {
    Optional<MovimentacaoEstoque> findTopByProdutoOrderByDataValidadeAsc(Produto produto);

    @Query("SELECT MIN(me.dataValidade) FROM MovimentacaoEstoque me WHERE me.produto = :produto AND me.dataValidade IS NOT NULL")
    Optional<LocalDate> findEarliestDataValidadeByProduto(Produto produto);
}