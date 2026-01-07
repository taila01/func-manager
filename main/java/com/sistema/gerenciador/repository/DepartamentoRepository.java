package com.sistema.gerenciador.repository;

import com.sistema.gerenciador.model.Departamentos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRepository extends JpaRepository<Departamentos, Long> {
}
