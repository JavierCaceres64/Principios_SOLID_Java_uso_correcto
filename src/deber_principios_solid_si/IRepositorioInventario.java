/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package deber_principios_solid_si;

import java.util.Optional;

/**
 *
 * @author Javier
 */
public interface IRepositorioInventario {
    Optional<Producto> buscarPorId(String id);
    void actualizarProducto(Producto producto);
}

