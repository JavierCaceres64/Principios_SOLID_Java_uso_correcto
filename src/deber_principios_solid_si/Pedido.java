/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author Javier
 */
class Pedido {
    private long id;
    private Cliente cliente;
    private List<ItemPedido> items;
    private double total;
    private String estado;
 
    public Pedido(long id, Cliente cliente) {
        this.id     = id;
        this.cliente = cliente;
        this.items  = new ArrayList<>();
        this.estado = "PENDIENTE";
    }
 
    public void agregarItem(ItemPedido item) { items.add(item); }
    public long getId()                       { return id; }
    public Cliente getCliente()               { return cliente; }
    public List<ItemPedido> getItems()        { return items; }
    public double getTotal()                  { return total; }
    public void setTotal(double total)        { this.total = total; }
    public String getEstado()                 { return estado; }
    public void setEstado(String estado)      { this.estado = estado; }
}
