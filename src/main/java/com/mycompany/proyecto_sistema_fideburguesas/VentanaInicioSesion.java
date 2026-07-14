// Ventana de Inicio de Sesión

package com.mycompany.proyecto_sistema_fideburguesas;

import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class VentanaInicioSesion extends javax.swing.JFrame {
    
    private static final String ARCHIVO_USUARIOS = "usuarios.dat";
    
    public VentanaInicioSesion() {
        initComponents();
        cargarUsuarios();
    }
    
    //Método de guardar los usuarios en el archivo usuarios.dat 
    private void guardarUsuario(ArrayList<Usuario>usuario){

    try {
        FileOutputStream archivo = new FileOutputStream(ARCHIVO_USUARIOS);
        ObjectOutputStream escritor = new ObjectOutputStream(archivo);

        escritor.writeObject(usuario);

        escritor.close();
        archivo.close();

    } catch (IOException e) {
        JOptionPane.showMessageDialog(this,
                "Error al guardar los usuarios.");
    }

    }
    //Método para cargar los Usuarios 
    private ArrayList<Usuario> cargarUsuarios() {

        ArrayList<Usuario> usuarios = new ArrayList<>();

        File archivo = new File(ARCHIVO_USUARIOS);

        if (!archivo.exists()) {

            // Vamos a utilizar usuarios predeterminados para poder acceder a las ventanas
            // de acuerdo a cada rol
            // IMPORTANTE PARA PODER INGRESAR
            // Usuarios predeterminados del sistema:
            // Administrador -> Usuario: admin | Contraseña: 1234
            // Cajero -> Usuario: cajero | Contraseña: 1234
            // Personal de Cocina -> Usuario: cocina | Contraseña: 1234
            
            usuarios.add(new Administrador(1, "admin", "1234"));
            usuarios.add(new Cajero(2, "cajero", "1234"));
            usuarios.add(new PersonalCocina(3, "cocina", "1234"));

            guardarUsuario(usuarios);

            return usuarios;
        }

        try {
            //para abrir los archivos y recuperar la lista
            FileInputStream entrada = new FileInputStream(archivo);
            ObjectInputStream lector = new ObjectInputStream(entrada);

            usuarios = (ArrayList<Usuario>) lector.readObject();
            
            // Cerrar los flujos de lectura.
            lector.close();
            entrada.close();

        } catch (IOException | ClassNotFoundException e) {

            JOptionPane.showMessageDialog(this,
                "Error al cargar los usuarios.");

        }
        //Retornar los usuarios cargados
        return usuarios;

    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1_Fideburguesas = new javax.swing.JLabel();
        LabelUsuario = new javax.swing.JLabel();
        jTextFieldUsuario = new javax.swing.JTextField();
        jLabelContra = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        jButtonIniciarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1_Fideburguesas.setText("FIDEBURGUESAS");

        LabelUsuario.setText("Usuario");

        jLabelContra.setText("Contraseña");

        jButtonIniciarSesion.setText("Iniciar Sesión");
        jButtonIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonIniciarSesionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(144, 144, 144)
                                .addComponent(jLabel1_Fideburguesas, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(167, 167, 167)
                                .addComponent(LabelUsuario))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(161, 161, 161)
                                .addComponent(jLabelContra))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(112, 112, 112)
                                .addComponent(jTextFieldUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(145, 145, 145)
                        .addComponent(jButtonIniciarSesion)))
                .addContainerGap(114, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1_Fideburguesas)
                .addGap(29, 29, 29)
                .addComponent(LabelUsuario)
                .addGap(18, 18, 18)
                .addComponent(jTextFieldUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabelContra)
                .addGap(18, 18, 18)
                .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(jButtonIniciarSesion)
                .addContainerGap(52, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonIniciarSesionActionPerformed
        
        // Obtener el usuario y la contraseña ingresados
        String usuarioIngresado = jTextFieldUsuario.getText();
        String contrasenaIngresada = String.valueOf(jPasswordField1.getPassword());
        
        //Cargar la lista de usuarios 
        ArrayList<Usuario> usuarios = cargarUsuarios();
        
        // Recorrer la lista para validar las credenciales
        for (Usuario usuario : usuarios) {

            if (usuario.iniciarSesion(usuarioIngresado, contrasenaIngresada)) {

                JOptionPane.showMessageDialog(this,
                        "Bienvenido " + usuario.getNombreUsuario());

                // Abrir la ventana según el tipo de usuario
                if (usuario instanceof Administrador) {

                    VentanaAdministrador ventanaAdmin = new VentanaAdministrador();
                    ventanaAdmin.setVisible(true);

                } else if (usuario instanceof Cajero) {

                    VentanaCajero ventanaCajero = new VentanaCajero();
                    ventanaCajero.setVisible(true);

            } else if (usuario instanceof PersonalCocina) {

                VentanaPersonalCocina ventanaCocina = new VentanaPersonalCocina();
                ventanaCocina.setVisible(true);

            }

            // Cerrar la ventana de inicio de sesión
            this.dispose();
            return;
        }
    }

    // Si no encontró ningún usuario válido
    JOptionPane.showMessageDialog(this,
            "Usuario o contraseña incorrectos.");

        
    }//GEN-LAST:event_jButtonIniciarSesionActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VentanaInicioSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaInicioSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaInicioSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaInicioSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaInicioSesion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LabelUsuario;
    private javax.swing.JButton jButtonIniciarSesion;
    private javax.swing.JLabel jLabel1_Fideburguesas;
    private javax.swing.JLabel jLabelContra;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextFieldUsuario;
    // End of variables declaration//GEN-END:variables
}
