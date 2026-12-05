/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class TarjetaCredito extends MetodoPago {
    private String numeroTarjeta;
    private String fechaExpiracion; // Formato MM/AA (ej. 08/28)

    public TarjetaCredito() {
        super();
    }

    public TarjetaCredito(String titular, String correoComprobante, String numeroTarjeta, String fechaExpiracion) {
        super(titular, correoComprobante);
        this.numeroTarjeta = numeroTarjeta;
        this.fechaExpiracion = fechaExpiracion;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(String fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    @Override
    public boolean validarFormatoEspecifico() {
        if (this.numeroTarjeta == null || this.fechaExpiracion == null) {
            return false;
        }
        // Regex 1: Exactamente 16 dígitos numéricos
        boolean tarjetaOk = this.numeroTarjeta.matches("^\\d{16}$");
        // Regex 2: Mes del 01 al 12 + "/" + 2 dígitos de año (ej. 05/29)
        boolean fechaOk = this.fechaExpiracion.matches("^(0[1-9]|1[0-2])/\\d{2}$");

        return tarjetaOk && fechaOk;
    }

    @Override
    public boolean validarDatos() {
        return validarCorreoRegex() && validarFormatoEspecifico();
    }

    @Override
    public String procesarPago(double monto) {
        if (!validarDatos()) {
            return "PAGO RECHAZADO (Tarjeta): Datos inválidos para " + getTitular();
        }
        String ultimos4 = this.numeroTarjeta.substring(12, 16);
        return "PAGO APROBADO con Tarjeta ****" + ultimos4 + "\n"
             + "Titular: " + getTitular() + "\n"
             + "Monto cobrado: $" + monto + "\n"
             + "Comprobante enviado a: " + getCorreoComprobante();
    }
}