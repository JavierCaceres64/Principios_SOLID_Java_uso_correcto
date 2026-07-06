/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
public class PagoTC implements IMetodoPago {
    @Override
    public boolean soporta(String tipo) {
        return "TARJETA_CREDITO".equals(tipo);
    }
    @Override
    public void procesar(double monto) {
        System.out.println("\n===PAGO CON TARGETA DE CREDITO ===");
        System.out.println("Tarjeta de credito: validando CVV y limite...");
        System.out.println("Cargo de $" + monto + " aplicado exitosamente.");
    }
}
