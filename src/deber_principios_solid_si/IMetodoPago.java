/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
public interface IMetodoPago {
    void procesar(double monto);
    boolean soporta(String tipo);
}
