/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
public class Alertas implements ServicioAlertas {
    @Override
    public void enviarAlertaStockBajo(Producto producto) {
        System.out.println("ALERTA: Stock bajo en '"
            + producto.getNombre() + "' — " + producto.getStock() + " unidades restantes");
    }
}
