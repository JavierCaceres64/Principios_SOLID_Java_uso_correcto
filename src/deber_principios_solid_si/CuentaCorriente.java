/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
class CuentaCorriente extends Cuenta implements ICuentaRetirable {
    public CuentaCorriente(double saldoInicial) {
        super(saldoInicial);
    }
 
    @Override
    public void retirar(double monto) {
        if (monto > saldo) throw new IllegalArgumentException("Saldo insuficiente");
        saldo -= monto;
        System.out.println("Retiro de $" + monto + " exitoso. Saldo restante: $" + saldo);
    }
}