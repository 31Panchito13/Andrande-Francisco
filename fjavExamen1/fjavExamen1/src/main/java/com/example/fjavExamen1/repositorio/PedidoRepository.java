package com.example.fjavExamen1.repositorio;

import com.example.fjavExamen1.modelo.entidad.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByClienteId(Long clienteId);
}
