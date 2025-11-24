package Interfaces;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Pedido implements Pagable {

    private final List<Producto> productos;
    private EstadoPedido estado;
    private final Cliente cliente;

    public Pedido(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser null");
        }
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.estado = EstadoPedido.PENDIENTE;
    }

    public void agregarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser null");
        }
        productos.add(producto);
        cliente.notificar("Se agregó el producto '" + producto.getNombre() + "' al pedido.");
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Cambia el estado del pedido y notifica al cliente.
     */
    public void cambiarEstado(EstadoPedido nuevoEstado) {
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El estado no puede ser null");
        }
        this.estado = nuevoEstado;
        cliente.notificar("El pedido cambió de estado a: " + nuevoEstado);
    }

    @Override
    public double calcularTotal() {
        double total = 0.0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "cliente=" + cliente +
                ", estado=" + estado +
                ", total=" + calcularTotal() +
                '}';
    }
}
