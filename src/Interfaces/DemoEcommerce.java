package Interfaces;


import Interfaces.Cliente;

public class DemoEcommerce {

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Daiana", "daiana@example.com");

        Producto p1 = new Producto("Mouse", 5000);
        Producto p2 = new Producto("Teclado", 8000);
        Producto p3 = new Producto("Monitor", 60000);

        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(p1);
        pedido.agregarProducto(p2);
        pedido.agregarProducto(p3);

        System.out.println("Total del pedido sin descuento: $" + pedido.calcularTotal());

        // Pagamos con tarjeta con 10% de descuento
        PagoConDescuento tarjeta = new TarjetaCredito("1234-5678-9999-0000", "Daiana", 0.10);
        double montoConDescuento = tarjeta.aplicarDescuento(pedido.calcularTotal());
        tarjeta.procesarPago(montoConDescuento);
        pedido.cambiarEstado(EstadoPedido.PAGADO);

        // Alternativamente podríamos pagar con PayPal
        PagoConDescuento paypal = new PayPal("daiana@paypal.com", 0.05);
        double montoConDescuentoPaypal = paypal.aplicarDescuento(pedido.calcularTotal());
        paypal.procesarPago(montoConDescuentoPaypal);
    }
}
