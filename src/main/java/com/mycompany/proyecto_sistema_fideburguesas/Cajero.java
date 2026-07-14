// Clase Cajero
package com.mycompany.proyecto_sistema_fideburguesas;

// Herencia de la clase Usuario
public class Cajero extends Usuario {
    
    //Constructor
    public Cajero(int idUsuario, String nombreUsuario, String contrasena){
        //Llamar al constructor de Usuario
        super (idUsuario, nombreUsuario, contrasena);
    }
    
    //Métodos aún en blanco porque para esta entrega no se han utilizado
    
    public void registrarPedido() {

    }

    public void generarFactura() {

    }

    public void consultarPedidos() {

    }
    
    @Override
    public void mostrarMenu(){
        
    }
}
