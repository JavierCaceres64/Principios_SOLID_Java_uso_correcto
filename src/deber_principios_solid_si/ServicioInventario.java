/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
class ServicioInventario {
    private final IRepositorioInventario repositorio;  
    private final ServicioAlertas       alertas;       
    private static final int            UMBRAL_ALERTA = 10;
 
    public ServicioInventario(IRepositorioInventario repositorio, ServicioAlertas alertas) {
        this.repositorio = repositorio;
        this.alertas     = alertas;
    }
 
    public void descontarStock(String productoId, int cantidad) {
        Producto producto = repositorio.buscarPorId(productoId)
            .orElseThrow(() -> new IllegalStateException(
                "Producto no encontrado: " + productoId));
 
        if (producto.getStock() < cantidad) {
            throw new IllegalStateException("Stock insuficiente para: " + producto.getNombre());
        }
 
        producto.setStock(producto.getStock() - cantidad);
        repositorio.actualizarProducto(producto);
        System.out.println("Stock actualizado: " + producto.getNombre()
            + " → " + producto.getStock() + " unidades");
 
        if (producto.getStock() < UMBRAL_ALERTA) {
            alertas.enviarAlertaStockBajo(producto);
        }
    }
}
