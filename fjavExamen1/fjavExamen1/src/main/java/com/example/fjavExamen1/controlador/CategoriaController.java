package com.example.fjavExamen1.controlador;

import com.example.fjavExamen1.modelo.entidad.Categoria;
import com.example.fjavExamen1.repositorio.CategoriaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin
public class CategoriaController {
    private final CategoriaRepository repo;
    public CategoriaController(CategoriaRepository repo){this.repo = repo;}

    @GetMapping
    public List<Categoria> all(){ return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> get(@PathVariable Long id){
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Categoria create(@RequestBody Categoria categoria){ return repo.save(categoria); }

    @PutMapping("/{id}")
    public ResponseEntity<Categoria> update(@PathVariable Long id, @RequestBody Categoria cat){
        return repo.findById(id).map(existing -> {
            existing.setNombre(cat.getNombre());
            existing.setDescripcion(cat.getDescripcion());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
