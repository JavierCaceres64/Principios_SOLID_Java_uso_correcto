/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
public class GeneradorFacturaPDF implements IGeneradorPDF {
   @Override
    public void generarReportePDF(Pedido pedido) {
        System.out.println("Generando factura para pedido #" + pedido.getId());
        System.out.println("Cliente : " + pedido.getCliente().getNombre());
        System.out.println("Total   : $" + pedido.getTotal());
        System.out.println("Estado  : " + pedido.getEstado());
    }
}
 
class GeneradorReporteExcel implements GeneradorExcel {
    @Override
    public void generarReporteExcel(Pedido pedido) {
        System.out.println("Exportando pedido #" + pedido.getId() + " a hoja de calculo");
        pedido.getItems().forEach(item ->
            System.out.println("" + item.getProducto().getNombre()
                + " x" + item.getCantidad()
                + " = $" + (item.getProducto().getPrecio() * item.getCantidad()))
        );
    }
}
