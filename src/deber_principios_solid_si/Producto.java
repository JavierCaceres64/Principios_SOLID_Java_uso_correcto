/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
class Producto {
    private final String id;
    private final String nombre;
    private int stock;
    private final double precio;
 
    public Producto(String id, String nombre, int stock, double precio) {
        this.id     = id;
        this.nombre = nombre;
        this.stock  = stock;
        this.precio = precio;
    }
 
    public String getId()        { return id; }
    public String getNombre()    { return nombre; }
    public int getStock()        { return stock; }
    public void setStock(int s)  { this.stock = s; }
    public double getPrecio()    { return precio; }
}
