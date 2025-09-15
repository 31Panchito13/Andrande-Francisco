package com.example.fjavExamen1.servicio;

import com.example.fjavExamen1.modelo.entidad.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteService {
    Cliente save(Cliente c);
    List<Cliente> findAll();
    Optional<Cliente> findById(Long id);
    void delete(Long id);
}
