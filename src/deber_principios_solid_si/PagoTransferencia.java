/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
class PagoTransferencia implements IMetodoPago {
    @Override
    public boolean soporta(String tipo) {
        return "TRANSFERENCIA".equals(tipo);
    }
    @Override
    public void procesar(double monto) {
        System.out.println("\n===PAGO CON TRANSFERENCIA ===");
        System.out.println("Transferencia bancaria: validando destino.");
        System.out.println("Transferencia de $" + monto + " completada.");
    }
}
