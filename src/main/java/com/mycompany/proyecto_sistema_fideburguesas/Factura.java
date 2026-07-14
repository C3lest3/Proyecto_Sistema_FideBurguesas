// Clase Factura
package com.mycompany.proyecto_sistema_fideburguesas;

import java.util.Date;
import java.io.Serializable;
//Se implementa el serializable para almacenar 
public class Factura implements Serializable{
    
    // Atributos
    private int idFactura;
    private Date fecha;
    private double total;
    private String archivo;

    private Pedido pedido;

    // Constructor
    public Factura(int idFactura, Pedido pedido) {
        this.idFactura = idFactura;
        this.fecha = new Date();
        this.pedido = pedido;
        this.total = pedido.getTotal();
    }

    // Getters y Setters

    public int getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }

    public Date getFecha() {
        return fecha;
    }

    public double getTotal() {
        return total;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public Pedido getPedido() {
        return pedido;
    }

    // Métodos aún no utilizados para esta entrega

    public void generarFactura() {

    }

    public void exportarArchivo() {

    }
    
}
