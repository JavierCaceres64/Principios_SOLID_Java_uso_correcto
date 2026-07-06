/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
public interface IGeneradorPDF {
    void generarReportePDF(Pedido pedido);
}
 
interface GeneradorExcel {
    void generarReporteExcel(Pedido pedido);
}
 
interface EnviadorReporte {
    void enviarPorEmail(Pedido pedido, String destinatario);
}
 
interface PublicadorDashboard {
    void publicarEnDashboard(Pedido pedido);
}
 
interface ArchivorCloud {
    void archivarEnServidor(Pedido pedido);
}
