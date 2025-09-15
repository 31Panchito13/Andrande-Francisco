package com.example.fjavExamen1.repositorio;

import com.example.fjavExamen1.modelo.entidad.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCategoriaId(Long categoriaId);
}
