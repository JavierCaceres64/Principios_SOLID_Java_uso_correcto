/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
public class ServidorPedidos {
   private final ValidarPedido   validador;
    private final CalculadorPedido  calculador;
    private final RepositorioPedido repositorioPedido;
    private final NotificadorPedido notificador;
 
    public ServidorPedidos(ValidarPedido validador, CalculadorPedido calculador,
                           RepositorioPedido repositorioPedido, NotificadorPedido notificador) {
        this.validador         = validador;
        this.calculador        = calculador;
        this.repositorioPedido = repositorioPedido;
        this.notificador       = notificador;
    }
 
    public void procesarPedido(Pedido pedido) {
        validador.validar(pedido);
 
        double total = calculador.calcularTotal(pedido);
        pedido.setTotal(total);
        pedido.setEstado("CALCULADO");
        System.out.println("Total calculado: $" + total);
 
        pedido.setEstado("GUARDADO");
        repositorioPedido.guardar(pedido);
 
        pedido.setEstado("NOTIFICADO");
        notificador.notificarConfirmacion(pedido);
    }
}
