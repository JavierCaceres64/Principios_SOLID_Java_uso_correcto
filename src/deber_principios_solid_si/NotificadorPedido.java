/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
public class NotificadorPedido {
   public void notificarConfirmacion(Pedido pedido) {
        System.out.println("Para: " + pedido.getCliente().getEmail());
        System.out.println("Asunto: Pedido #" + pedido.getId() + " confirmado");
        System.out.println("Cuerpo: Su pedido fue procesado. Total: $" + pedido.getTotal());
    }
}
