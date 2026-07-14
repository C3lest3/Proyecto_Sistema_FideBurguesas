// Clase Combo
package com.mycompany.proyecto_sistema_fideburguesas;

import java.util.ArrayList;
import java.io.Serializable;
//Se implementa el serializable para almacenar 
public class Combo implements Serializable {
    
    // Atributos
    private int idCombo;
    private String nombre;
    private double precio;

    private ArrayList<Producto> productos;

    // Constructor
    public Combo(int idCombo, String nombre, double precio) {
        this.idCombo = idCombo;
        this.nombre = nombre;
        this.precio = 0;
        this.productos = new ArrayList<>();
    }

    // Getters y Setters

    public int getIdCombo() {
        return idCombo;
    }

    public void setIdCombo(int idCombo) {
        this.idCombo = idCombo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
        //Igual que con calcular precio, no tiene setter por lo mismo
    }

    // Métodos

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void eliminarProducto(Producto producto) {
        productos.remove(producto);
    }

    public void calcularPrecio() {

    }

    @Override
    public String toString() {
        return nombre;
    }    
    
}
