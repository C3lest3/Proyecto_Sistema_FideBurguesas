// Clase Administrador
package com.mycompany.proyecto_sistema_fideburguesas;

// Herencia de clase Usuario
public class Administrador extends Usuario {
    
    public Administrador(int idUsuario, String nombreUsuario, String contrasena){
        //Llamar al constructor de Usuario
        super (idUsuario, nombreUsuario, contrasena);
    }
    
    //Métodos aún en blanco porque para esta entrega no se han utilizado
    public void registrarProducto() {

    }

    public void modificarProducto() {

    }

    public void eliminarProducto() {

    }

    public void crearCombo() {

    }
    
    @Override
    public void mostrarMenu(){
        
    }
}
