/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
class CuentaInversion extends Cuenta {
    private final boolean periodoBloqueo;
    private final String fechaVencimientoBloqueo;
 
    public CuentaInversion(double saldoInicial, boolean periodoBloqueo, String fechaVencimiento) {
        super(saldoInicial);
        this.periodoBloqueo            = periodoBloqueo;
        this.fechaVencimientoBloqueo   = fechaVencimiento;
    }
 
    public boolean puedeRetirar() {
        return !periodoBloqueo;
    }
 
    public String getFechaVencimientoBloqueo() {
        return fechaVencimientoBloqueo;
    }
}
