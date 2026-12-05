/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public abstract class MetodoPago implements Pagable {
    private String titular;
    private String correoComprobante;

    public MetodoPago() {
    }

    public MetodoPago(String titular, String correoComprobante) {
        this.titular = titular;
        this.correoComprobante = correoComprobante;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getCorreoComprobante() {
        return correoComprobante;
    }

    public void setCorreoComprobante(String correoComprobante) {
        this.correoComprobante = correoComprobante;
    }

    // Método concreto compartido: valida con REGEX que el correo tenga formato real
    public boolean validarCorreoRegex() {
        if (this.correoComprobante == null) {
            return false;
        }
        // Patrón Regex: usuario + @ + dominio + .extensión (ej. juan@gmail.com)
        return this.correoComprobante.matches("^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$");
    }

    // Método abstracto: cada hijo define su propia regla de validación específica
    public abstract boolean validarFormatoEspecifico();
}
