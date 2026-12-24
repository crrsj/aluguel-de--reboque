package br.com.reboque.repository;

import br.com.reboque.entity.Locacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface LocacaoRepository extends JpaRepository<Locacao,Long> {

    @Query("""
        SELECT l FROM Locacao l
        JOIN FETCH l.cliente
        JOIN FETCH l.reboque
        WHERE l.id = :id
    """)
    Optional<Locacao> buscarPorIdComRelacionamentos(
            @Param("id") Long id
    );
}
