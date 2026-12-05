/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import javax.swing.JOptionPane;
import modelo.Pagable;
import modelo.TarjetaCredito;
import modelo.TransferenciaBancaria;

/**
 *
 * @author ASUS
 */
public class MainPasarela {
    public static void main(String[] args) {
        // Caso 1: Tarjeta válida (16 dígitos, fecha 09/28 y correo real)
        Pagable pago1 = new TarjetaCredito(
            "Luis Andrade",
            "luis.andrade@gmail.com",
            "4532015112830366",
            "09/28"
        );

        // Caso 2: Transferencia válida (4 letras mayúsculas + guion + 10 dígitos)
        Pagable pago2 = new TransferenciaBancaria(
            "María Torres",
            "maria.torres@outlook.com",
            "PICH-2204589631"
        );

        // Caso 3: Tarjeta rechazada por Regex (mes "15" no existe y faltan dígitos)
        Pagable pago3 = new TarjetaCredito(
            "Pedro Gómez",
            "pedro@gmail.com",
            "45320151",
            "15/28"
        );

        // Polimorfismo: tratamos todos los medios de pago bajo el mismo contrato Pagable
        Pagable[] carritoPagos = {pago1, pago2, pago3};

        for (int i = 0; i < carritoPagos.length; i++) {
            String resultado = carritoPagos[i].procesarPago(45.50);
            JOptionPane.showMessageDialog(
                null,
                resultado,
                "Pasarela de Pagos - Transacción #" + (i + 1),
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}