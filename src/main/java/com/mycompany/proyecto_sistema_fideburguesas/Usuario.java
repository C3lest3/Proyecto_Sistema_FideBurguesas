// Clase Usuario

package com.mycompany.proyecto_sistema_fideburguesas;

import java.io.Serializable;
// Se crea la clase abstracta pata poder crear los diferentes tipos de usuario: admin, cajero, cocina, etc.
// También implementa el serializable para almacenar los usuarios 
public abstract class Usuario implements Serializable{
    
    //Atributos
    private int idUsuario;
    private String nombreUsuario;
    private String contrasena;
    
    
    //Constructores
    public Usuario(int idUsuario, String nombreUsuario, String contrasena){
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;        
    }
    
    //Getters y setters
    
    public int getIdUsuario(){
        return idUsuario;
    }
    
    public void setIdUsuario(int idUsuario){
        this.idUsuario = idUsuario;
    }
    
    public String getNombreUsuario(){
        return nombreUsuario;
    }
    
    public void setNombreUsuario(String nombreUsuario){
        this.nombreUsuario = nombreUsuario;
    }
    
    public String getContrasena(){
        return contrasena;
    }
    
    public void setContrasena(String contrasena){
        this.contrasena = contrasena;
    }
    
    //Métodos
    
    //Iniciar Sesión
    public boolean iniciarSesion(String usuario, String contrasena) {
        return validarCredenciales(usuario, contrasena);
    }

    // Cerrar sesión
    public void cerrarSesion() {
    // La ventana será la encargada de cerrarse y regresar al login.
    }

    // Validar credenciales
    public boolean validarCredenciales(String usuario, String contrasena) {
        return this.nombreUsuario.equals(usuario)
            && this.contrasena.equals(contrasena);
    }

    // Método abstracto
    public abstract void mostrarMenu();
}