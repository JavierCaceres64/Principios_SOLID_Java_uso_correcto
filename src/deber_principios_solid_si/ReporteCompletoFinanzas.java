/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
class ReporteCompletoFinanzas implements IGeneradorPDF, GeneradorExcel, ArchivorCloud {
    @Override
    public void generarReportePDF(Pedido pedido) {
        System.out.println("Reporte financiero completo para pedido #" + pedido.getId());
    }
    @Override
    public void generarReporteExcel(Pedido pedido) {
        System.out.println("Datos exportados para analisis financiero");
    }
    @Override
    public void archivarEnServidor(Pedido pedido) {
        System.out.println("Pedido #" + pedido.getId() + " archivado en servidor");
    }
}
