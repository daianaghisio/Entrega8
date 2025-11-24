package Interfaces;

public class PayPal implements PagoConDescuento {

    private String emailCuenta;
    private double porcentajeDescuento;

    public PayPal(String emailCuenta, double porcentajeDescuento) {
        this.emailCuenta = emailCuenta;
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
        System.out.println("Procesando pago con PayPal de la cuenta "
                + emailCuenta + " por $" + String.format("%.2f", monto));
    }
}
