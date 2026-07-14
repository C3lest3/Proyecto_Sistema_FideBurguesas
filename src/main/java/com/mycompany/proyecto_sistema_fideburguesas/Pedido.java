// Clase Pedido

package com.mycompany.proyecto_sistema_fideburguesas;

import java.util.ArrayList;
import java.util.Date;
import java.io.Serializable;
//Se implementa el serializable para almacenar 

public class Pedido implements Serializable {
    
    //Atributos
    
    private int idPedido;
    private Date fecha;
    private String estado;
    private double total;
    
    private ArrayList<DetallePedido> detalles;
    
    //Constructor
    public Pedido(int idPedido, Date fecha, String estado, double total){
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
        this.detalles = new ArrayList<>();
    }
    
    //Getters y setters
    
    // Getters y Setters

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getTotal() {
        return total;
        //Decidí no ponerle un setter ya que el total se calculará a partir de los productos
    }

    // Métodos

    public void calcularTotal() {

    }

    public void cambiarEstado(String estado) {
        this.estado = estado;
    }

    public void agregarItem(DetallePedido detalle) {
        detalles.add(detalle);
    }

    public void eliminarItem(DetallePedido detalle) {
        detalles.remove(detalle);
    }
}
