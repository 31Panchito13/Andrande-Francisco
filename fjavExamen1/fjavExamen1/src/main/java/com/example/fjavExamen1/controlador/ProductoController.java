package com.example.fjavExamen1.controlador;

import com.example.fjavExamen1.modelo.entidad.Producto;
import com.example.fjavExamen1.repositorio.ProductoRepository;
import com.example.fjavExamen1.repositorio.CategoriaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin
public class ProductoController {
    private final ProductoRepository repo;
    private final CategoriaRepository categoriaRepo;
    public ProductoController(ProductoRepository repo, CategoriaRepository categoriaRepo){
        this.repo = repo; this.categoriaRepo = categoriaRepo;
    }

    @GetMapping
    public List<Producto> all(){ return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> get(@PathVariable Long id){
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/categoria/{categoriaId}")
    public List<Producto> productosPorCategoria(@PathVariable Long categoriaId){
        return repo.findByCategoriaId(categoriaId);
    }

    @PostMapping
    public ResponseEntity<Producto> create(@RequestBody Producto producto){
        if(producto.getCategoria() != null && producto.getCategoria().getId() != null){
            categoriaRepo.findById(producto.getCategoria().getId()).ifPresent(producto::setCategoria);
        }
        Producto p = repo.save(producto);
        return ResponseEntity.ok(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> update(@PathVariable Long id, @RequestBody Producto nuevo){
        Optional<Producto> opt = repo.findById(id);
        if(opt.isEmpty()) return ResponseEntity.notFound().build();
        Producto p = opt.get();
        p.setNombre(nuevo.getNombre());
        p.setDescripcion(nuevo.getDescripcion());
        p.setPrecio(nuevo.getPrecio());
        if(nuevo.getCategoria()!=null && nuevo.getCategoria().getId()!=null){
            categoriaRepo.findById(nuevo.getCategoria().getId()).ifPresent(p::setCategoria);
        }
        return ResponseEntity.ok(repo.save(p));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
