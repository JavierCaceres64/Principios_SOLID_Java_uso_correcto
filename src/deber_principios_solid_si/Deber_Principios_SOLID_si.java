/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package deber_principios_solid_si;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Javier
 */
public class Deber_Principios_SOLID_si {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        System.out.println("========================================");
        System.out.println("  SISTEMA CON PRINCIPIOS SOLID");
        System.out.println("========================================\n");
 
        Cliente  cliente = new Cliente("Javier Caceres", "javvCaceres@gmail.com");
        Pedido   pedido  = new Pedido(2001L, cliente);
        Producto laptop  = new Producto("P001", "Laptop Gaming",     15, 1200.00);
        Producto mouse   = new Producto("P002", "Mouse Inalambrico", 50,   35.00);
        pedido.agregarItem(new ItemPedido(laptop, 1));
        pedido.agregarItem(new ItemPedido(mouse,  2));
        
        System.out.println("===========[PRINCIPIO S]===========");
        System.out.println("Uso de SOLID: Cada clase tiene una sola responsabilidad");
        ServidorPedidos servicioPedidos = new ServidorPedidos(
            new ValidarPedido(),
            new CalculadorPedido(),
            new RepositorioPedido(),
            new NotificadorPedido()
        );
        servicioPedidos.procesarPedido(pedido);
        System.out.println();
        System.out.println("===========[PRINCIPIO O]===========");
        System.out.println("Uso de SOLID: Agregar CRYPTO sin modificar ProcesadorPagos");
        List<IMetodoPago> metodos = new ArrayList<>();
        metodos.add(new PagoTC());
        metodos.add(new PagoTransferencia());
        metodos.add(new PagoCrypto());           
        ProcesadorPagos procesadorPagos = new ProcesadorPagos(metodos);
        procesadorPagos.procesar("TARJETA_CREDITO", pedido.getTotal());
        procesadorPagos.procesar("TRANSFERENCIA",   150.00);
        procesadorPagos.procesar("CRYPTO",          500.00);
        System.out.println();
 
        System.out.println("===========[PRINCIPIO L]===========");
        System.out.println("Uso de SOLID: CuentaCorriente sustituye a CuentaRetirable");
        CuentaCorriente cuentaCorriente = new CuentaCorriente(2000.00);
        SistemaRetiros sistemaRetiros = new SistemaRetiros();
        sistemaRetiros.procesarRetiro(cuentaCorriente, 500.00);  
 
        CuentaInversion cuentaInversion = new CuentaInversion(5000.00, true, "2026-12-31");
        System.out.println("Puede retirar?: " + cuentaInversion.puedeRetirar());
        System.out.println("Saldo disponible para inversion: $"
            + cuentaInversion.getSaldo());
        System.out.println("Vencimiento del bloqueo: "
            + cuentaInversion.getFechaVencimientoBloqueo());
        System.out.println();
        
        System.out.println("===========[PRINCIPIO I]===========");
        System.out.println("Uso de SOLID: Cada clase implementa solo lo que necesita");
        IGeneradorPDF  generadorPDF    = new GeneradorFacturaPDF();
        GeneradorExcel generadorExcel = new GeneradorReporteExcel();
        generadorPDF.generarReportePDF(pedido);    
        generadorExcel.generarReporteExcel(pedido); 
 
        ReporteCompletoFinanzas reporteFinanzas = new ReporteCompletoFinanzas();
        reporteFinanzas.generarReportePDF(pedido);
        reporteFinanzas.archivarEnServidor(pedido);
        System.out.println();
 
        System.out.println("===========[PRINCIPIO D]===========");
        System.out.println("Uso de SOLID: ServicioInventario depende de abstracciones");
        IRepositorioInventario repositorioInventario = new MongoBD();
        ServicioAlertas       servicioAlertas       = new Alertas();
        ServicioInventario    inventario             = new ServicioInventario(
            repositorioInventario, servicioAlertas  
        );
        inventario.descontarStock("P001", 8);
        System.out.println();
 
        System.out.println("========================================");
        System.out.println("  FIN - Todos los principios aplicados");
        System.out.println("========================================");
    }
}
   
