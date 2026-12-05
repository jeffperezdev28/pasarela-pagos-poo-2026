/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class TransferenciaBancaria extends MetodoPago {
    private String codigoCuenta; // Formato: BANCO-1234567890 (ej. PICH-0012345678)

    public TransferenciaBancaria() {
        super();
    }

    public TransferenciaBancaria(String titular, String correoComprobante, String codigoCuenta) {
        super(titular, correoComprobante);
        this.codigoCuenta = codigoCuenta;
    }

    public String getCodigoCuenta() {
        return codigoCuenta;
    }

    public void setCodigoCuenta(String codigoCuenta) {
        this.codigoCuenta = codigoCuenta;
    }

    @Override
    public boolean validarFormatoEspecifico() {
        if (this.codigoCuenta == null) {
            return false;
        }
        // Regex: 4 letras mayúsculas del banco + guion + 10 dígitos de cuenta
        return this.codigoCuenta.matches("^[A-Z]{4}-\\d{10}$");
    }

    @Override
    public boolean validarDatos() {
        return validarCorreoRegex() && validarFormatoEspecifico();
    }

    @Override
    public String procesarPago(double monto) {
        if (!validarDatos()) {
            return "PAGO RECHAZADO (Transferencia): Cuenta o correo inválido para " + getTitular();
        }
        return "TRANSFERENCIA EXITOSA desde cuenta " + this.codigoCuenta + "\n"
             + "Titular: " + getTitular() + "\n"
             + "Monto transferido: $" + monto + "\n"
             + "Comprobante enviado a: " + getCorreoComprobante();
    }
}