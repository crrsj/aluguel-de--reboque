package br.com.reboque.repository;

import br.com.reboque.entity.Reboque;
import br.com.reboque.enums.StatusReboque;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReboqueRepository extends JpaRepository<Reboque,Long> {
    boolean existsByPlaca(String placa);
    Page<Reboque> findAllByStatus(StatusReboque status, Pageable pageable);

    boolean existsByPlacaAndIdNot(String placaNormalizada, Long id);
}
