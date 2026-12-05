/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public interface Pagable {
    // Contrato: todo medio de pago debe validar sus datos y ejecutar el cobro
    public boolean validarDatos();
    public String procesarPago(double monto);
}