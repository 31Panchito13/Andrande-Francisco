package com.example.fjavExamen1.repositorio;

import com.example.fjavExamen1.modelo.entidad.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
