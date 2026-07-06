/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
public class RepositorioPedido {
   public void guardar(Pedido pedido) {
        System.out.println("pedidos Base de Datos (id, total, estado)("
            + pedido.getId() + ", " + pedido.getTotal() + ", '" + pedido.getEstado() + "')");
    }
}
