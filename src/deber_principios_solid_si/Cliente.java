/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;

/**
 *
 * @author Javier
 */
class Cliente {
    private final String nombre;
    private final String email;
 
    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email  = email;
    }
 
    public String getNombre() { return nombre; }
    public String getEmail()  { return email; }
}
