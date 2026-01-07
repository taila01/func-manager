package com.sistema.gerenciador.controller;

import com.sistema.gerenciador.model.Cargo;
import com.sistema.gerenciador.model.Departamentos;
import com.sistema.gerenciador.repository.CargoRepository;
import com.sistema.gerenciador.repository.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class GeralController {

    @Autowired
    private CargoRepository cargoRepository;

    @Autowired
    private DepartamentoRepository departamentoRepository;

    @GetMapping("/cargos")
    public List<Cargo> listarCargos() {
        return cargoRepository.findAll();
    }

    @PostMapping("/cargos")
    public Cargo salvarCargo(@RequestBody Cargo cargo) {
        return cargoRepository.save(cargo);
    }

    @GetMapping("/departamentos")
    public List<Departamentos> listarDepartamentos() {
        return departamentoRepository.findAll();
    }

    @PostMapping("/departamentos")
    public Departamentos salvarDepartamento(@RequestBody Departamentos departamento) {
        return departamentoRepository.save(departamento);
    }
}
