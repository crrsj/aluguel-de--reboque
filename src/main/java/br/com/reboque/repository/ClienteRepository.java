package br.com.reboque.repository;

import br.com.reboque.entity.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {

    boolean existsByTelefone(String telefone);

    boolean existsByRg(String rg);

    Optional<Cliente> findByRgAndAtivoTrue(String rg);

    Optional<Cliente> findByIdAndAtivoTrue(Long id);

    Page<Cliente> findAllByAtivoTrue(Pageable pageable);
}
