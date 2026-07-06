/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
class SistemaRetiros {
    public void procesarRetiro(ICuentaRetirable cuenta, double monto) {
        System.out.println("Procesando retiro de $" + monto + "...");
        cuenta.retirar(monto);
    }
}
