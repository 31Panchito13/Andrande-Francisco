package com.example.fjavExamen1.servicio.impl;

import com.example.fjavExamen1.modelo.entidad.Cliente;
import com.example.fjavExamen1.repositorio.ClienteRepository;
import com.example.fjavExamen1.servicio.ClienteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository repo;
    public ClienteServiceImpl(ClienteRepository repo){ this.repo = repo; }

    @Override
    public Cliente save(Cliente c){ return repo.save(c); }
    @Override
    public List<Cliente> findAll(){ return repo.findAll(); }
    @Override
    public Optional<Cliente> findById(Long id){ return repo.findById(id); }
    @Override
    public void delete(Long id){ repo.deleteById(id); }
}
