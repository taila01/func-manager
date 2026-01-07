package com.sistema.gerenciador.repository;

import com.sistema.gerenciador.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}
