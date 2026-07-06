/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

import java.util.Optional;

/**
 *
 * @author Javier
 */
public class MongoBD implements IRepositorioInventario {
    @Override
    public Optional<Producto> buscarPorId(String id) {
        System.out.println("id = '" + id + "'");
        return Optional.of(new Producto(id, "Laptop Gaming", 15, 1200.00));
    }
 
    @Override
    public void actualizarProducto(Producto producto) {
        System.out.println("stock = " + producto.getStock() + "id = '" + producto.getId() + "'");
    }
}
