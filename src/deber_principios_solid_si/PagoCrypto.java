/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
class PagoCrypto implements IMetodoPago {
    @Override
    public boolean soporta(String tipo) {
        return "CRYPTO".equals(tipo);
    }
    @Override
    public void procesar(double monto) {
        System.out.println("\n=== PAGO CON CRYPTOMONEDAS ===");
        System.out.println("Criptomoneda: verificando destino.");
        System.out.println("Transaccion de $" + monto + " confirmada.");
    }
}