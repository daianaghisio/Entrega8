package Interfaces;

public class TarjetaCredito implements PagoConDescuento {

    private String numero;
    private String titular;
    private double porcentajeDescuento; 

    public TarjetaCredito(String numero, String titular, double porcentajeDescuento) {
        this.numero = numero;
        this.titular = titular;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double aplicarDescuento(double montoOriginal) {
        if (porcentajeDescuento <= 0) {
            return montoOriginal;
        }
        return montoOriginal * (1 - porcentajeDescuento);
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago con Tarjeta de Crédito a nombre de "
                + titular + " por $" + String.format("%.2f", monto));
    }
}
