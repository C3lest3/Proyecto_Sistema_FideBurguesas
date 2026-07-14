// Clase Detalle del Pedido
package com.mycompany.proyecto_sistema_fideburguesas;

import java.io.Serializable;
//Se implementa el serializable para almacenar 
public class DetallePedido implements Serializable {
    
    // Atributos
    private int idDetalle;
    private Producto producto;
    private int cantidad;
    private double subtotal;

    // Constructor
    public DetallePedido(int idDetalle, Producto producto, int cantidad) {
        this.idDetalle = idDetalle;
        this.producto = producto;
        this.cantidad = cantidad;
        calcularSubtotal();
    }

    // Getters y Setters

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
        calcularSubtotal();
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        calcularSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }

    // Método

    public void calcularSubtotal() {
        subtotal = producto.getPrecio() * cantidad;
    }  
    
}
