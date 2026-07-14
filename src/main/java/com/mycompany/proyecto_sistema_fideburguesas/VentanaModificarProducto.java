//Ventana Modificar el Producto
package com.mycompany.proyecto_sistema_fideburguesas;

import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class VentanaModificarProducto extends javax.swing.JFrame {
    //Archivo donde se almacenaran los productos
    private static final String ARCHIVO_PRODUCTOS = "productos.dat";

    // Guardará el producto encontrado al buscarlo
    private Producto productoSeleccionado = null;    

    //Contsructor
    public VentanaModificarProducto() {
        initComponents();
    }
    //Método que guarda la lista de los productos en el archivo (Mismo usado en registrar producto)
    private void guardarProducto(ArrayList<Producto> productos){

        try {
            FileOutputStream archivo = new FileOutputStream(ARCHIVO_PRODUCTOS);
            ObjectOutputStream escritor = new ObjectOutputStream(archivo);

            escritor.writeObject(productos);

            escritor.close();
            archivo.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                "Error al guardar los productos.");
        }

    }   
    //Método que carga los productos almacenados en el archivo (Mismo de registrar producto)
    
    private ArrayList<Producto> cargarProductos(){

        ArrayList<Producto> productos = new ArrayList<>();

        File archivo = new File(ARCHIVO_PRODUCTOS);

        if (!archivo.exists()) {
            return productos;
        }

        try {

            FileInputStream entrada = new FileInputStream(archivo);
            ObjectInputStream lector = new ObjectInputStream(entrada);

            productos = (ArrayList<Producto>) lector.readObject();

            lector.close();
            entrada.close();

        } catch(IOException | ClassNotFoundException e){

            JOptionPane.showMessageDialog(this,
                "Error al cargar los productos.");

        }

        return productos;
    }        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        Buscar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jTextFieldNombre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextFieldPrecio = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextFieldStock = new javax.swing.JTextField();
        jButtonGuardarCambios = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("FIDEBURGUESAS");

        jLabel2.setText("ID Producto");

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        Buscar.setText("Buscar");
        Buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BuscarActionPerformed(evt);
            }
        });

        jLabel3.setText("Nombre");

        jLabel4.setText("Precio");

        jLabel5.setText("Stock");

        jTextFieldStock.setText("jTextField4");

        jButtonGuardarCambios.setText("Guardar cambios");
        jButtonGuardarCambios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonGuardarCambiosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(141, 141, 141)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButtonGuardarCambios)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel3)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(Buscar))
                                .addComponent(jLabel4)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jTextFieldPrecio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 173, Short.MAX_VALUE)
                                    .addComponent(jTextFieldNombre, javax.swing.GroupLayout.Alignment.LEADING))
                                .addComponent(jLabel5)
                                .addComponent(jTextFieldStock, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(166, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Buscar))
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTextFieldPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(jButtonGuardarCambios)
                .addGap(35, 35, 35))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    // Boton de buscar, lo hace por su ID y muestra la info
    private void BuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BuscarActionPerformed
        
        try {
            //El ID lo ingresa el admin
            int idBuscar = Integer.parseInt(jTextField1.getText());
            // Carga la lista de productos almacenados
            ArrayList<Producto> productos = cargarProductos();
            // Recorre la lista para buscar el producto
            for (Producto producto : productos) {

                if (producto.getIdProducto() == idBuscar) {
                    //Lo guarda para modificarlo
                    productoSeleccionado = producto;
                    // Muestra la información del producto en los campos de la ventana
                    jTextFieldNombre.setText(producto.getNombre());
                    jTextFieldPrecio.setText(String.valueOf(producto.getPrecio()));
                    jTextFieldStock.setText(String.valueOf(producto.getStock()));

                    return;
                }

            }

            JOptionPane.showMessageDialog(this,
                "Producto no encontrado.");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Ingrese un ID válido.");

        }

        
    }//GEN-LAST:event_BuscarActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed
    //Boton para guardar los cambios que modificamos
    private void jButtonGuardarCambiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonGuardarCambiosActionPerformed
        if (productoSeleccionado == null) {

            JOptionPane.showMessageDialog(this,
                "Primero debe buscar un producto.");

            return;
        }

        try {
            //Obtiene los nuevos datos que ingreso el admin
            String nombre = jTextFieldNombre.getText();
            double precio = Double.parseDouble(jTextFieldPrecio.getText());
            int stock = Integer.parseInt(jTextFieldStock.getText());

            // Modificar el producto seleccionado
            productoSeleccionado.modificarProducto(nombre, precio, stock);

            // Cargar nuevamente la lista
            ArrayList<Producto> productos = cargarProductos();

            // Buscar el producto dentro de la lista y reemplazarlo
            for (int i = 0; i < productos.size(); i++) {

                if (productos.get(i).getIdProducto() == productoSeleccionado.getIdProducto()) {

                    productos.set(i, productoSeleccionado);
                    break;

                }

            }

            // Guardar nuevamente el archivo
            guardarProducto(productos);

            JOptionPane.showMessageDialog(this,
                "Producto modificado correctamente.");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Ingrese valores válidos.");

        }
    }//GEN-LAST:event_jButtonGuardarCambiosActionPerformed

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
            java.util.logging.Logger.getLogger(VentanaModificarProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaModificarProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaModificarProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaModificarProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaModificarProducto().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Buscar;
    private javax.swing.JButton jButtonGuardarCambios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextFieldNombre;
    private javax.swing.JTextField jTextFieldPrecio;
    private javax.swing.JTextField jTextFieldStock;
    // End of variables declaration//GEN-END:variables
}
