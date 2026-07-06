/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deber_principios_solid_si;
import java.util.List;
/**
 *
 * @author Javier
 */
class ProcesadorPagos {
    private final List<IMetodoPago> metodosPago;
 
    public ProcesadorPagos(List<IMetodoPago> metodosPago) {
        this.metodosPago = metodosPago;
    }
 
    public void procesar(String tipoPago, double monto) {
        metodosPago.stream()
            .filter(m -> m.soporta(tipoPago))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(
                "Metodo de pago no soportado: " + tipoPago))
            .procesar(monto);
    }
}
