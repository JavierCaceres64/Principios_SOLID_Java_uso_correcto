/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
public class ValidarPedido {
    public void validar(Pedido pedido) {
        if (pedido.getItems().isEmpty()) {
            throw new IllegalArgumentException("El pedido no puede estar vacío");
        }
        for (ItemPedido item : pedido.getItems()) {
            if (item.getCantidad() <= 0) {
                throw new IllegalArgumentException("Cantidad invalida en el pedido");
            }
        }
        System.out.println("Pedido #" + pedido.getId() + " validado correctamente.");
    }
}
 
class CalculadorPedido {
    public double calcularTotal(Pedido pedido) {
        return pedido.getItems().stream()
            .mapToDouble(item -> item.getProducto().getPrecio() * item.getCantidad())
            .sum();
    }
}
