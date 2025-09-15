package com.example.fjavExamen1.controlador;

import com.example.fjavExamen1.modelo.entidad.*;
import com.example.fjavExamen1.repositorio.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin
public class PedidoController {
    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;
    private final ItemPedidoRepository itemRepo;
    private final ProductoRepository productoRepo;

    public PedidoController(PedidoRepository pedidoRepo, ClienteRepository clienteRepo,
                            ItemPedidoRepository itemRepo, ProductoRepository productoRepo){
        this.pedidoRepo = pedidoRepo;
        this.clienteRepo = clienteRepo;
        this.itemRepo = itemRepo;
        this.productoRepo = productoRepo;
    }

    @GetMapping
    public List<Pedido> all(){ return pedidoRepo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> get(@PathVariable Long id){
        return pedidoRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{clienteId}")
    public List<Pedido> pedidosPorCliente(@PathVariable Long clienteId){
        return pedidoRepo.findByClienteId(clienteId);
    }

    @GetMapping("/{pedidoId}/items")
    public List<ItemPedido> itemsDePedido(@PathVariable Long pedidoId){
        return itemRepo.findByPedidoId(pedidoId);
    }

    @GetMapping("/{pedidoId}/total")
    public ResponseEntity<BigDecimal> totalPedido(@PathVariable Long pedidoId){
        Optional<Pedido> p = pedidoRepo.findById(pedidoId);
        if(p.isEmpty()) return ResponseEntity.notFound().build();
        List<ItemPedido> items = itemRepo.findByPedidoId(pedidoId);
        BigDecimal total = items.stream()
                .map(ItemPedido::getSubTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return ResponseEntity.ok(total);
    }

    // Crear pedido con items (payload: clienteId + items [{productoId, cantidad}])
    public static class PedidoRequest {
        public Long clienteId;
        public List<ItemRequest> items;
        public static class ItemRequest{ public Long productoId; public Integer cantidad; }
    }

    @PostMapping
    public ResponseEntity<Pedido> create(@RequestBody PedidoRequest req){
        Optional<Cliente> cliOpt = clienteRepo.findById(req.clienteId);
        if(cliOpt.isEmpty()) return ResponseEntity.badRequest().build();

        Pedido pedido = new Pedido();
        pedido.setCliente(cliOpt.get());

        // Persistir pedido primero para obtener id
        Pedido saved = pedidoRepo.save(pedido);

        for(PedidoRequest.ItemRequest it : req.items){
            productoRepo.findById(it.productoId).ifPresent(prod -> {
                ItemPedido item = new ItemPedido();
                item.setPedido(saved);
                item.setProducto(prod);
                item.setCantidad(it.cantidad);
                item.setPrecioUnitario(prod.getPrecio());
                itemRepo.save(item);
            });
        }
        // Reload and return
        return pedidoRepo.findById(saved.getId()).map(ResponseEntity::ok).orElse(ResponseEntity.status(500).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(!pedidoRepo.existsById(id)) return ResponseEntity.notFound().build();
        pedidoRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
