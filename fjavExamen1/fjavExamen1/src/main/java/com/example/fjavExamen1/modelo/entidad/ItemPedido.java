package com.example.fjavExamen1.modelo.entidad;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "items_pedido")
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer cantidad;

    private BigDecimal precioUnitario;

    @ManyToOne
    @JoinColumn(name="producto_id")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name="pedido_id")
    private Pedido pedido;

    public BigDecimal getSubTotal(){
        if(precioUnitario == null || cantidad == null) return BigDecimal.ZERO;
        return precioUnitario.multiply(new BigDecimal(cantidad));
    }

    // getters y setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Integer getCantidad(){return cantidad;}
    public void setCantidad(Integer cantidad){this.cantidad=cantidad;}
    public BigDecimal getPrecioUnitario(){return precioUnitario;}
    public void setPrecioUnitario(BigDecimal precioUnitario){this.precioUnitario=precioUnitario;}
    public Producto getProducto(){return producto;}
    public void setProducto(Producto producto){this.producto=producto;}
    public Pedido getPedido(){return pedido;}
    public void setPedido(Pedido pedido){this.pedido=pedido;}
}
