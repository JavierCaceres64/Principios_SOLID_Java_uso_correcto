/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
    abstract class Cuenta {
    protected double saldo;
 
    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }
 
    public void depositar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto debe ser positivo");
        saldo += monto;
    }
 
    public double getSaldo() { return saldo; }
}

