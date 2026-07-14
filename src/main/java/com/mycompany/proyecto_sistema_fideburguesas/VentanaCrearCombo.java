// Ventana crear Combo
package com.mycompany.proyecto_sistema_fideburguesas;

import java.io.*;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class VentanaCrearCombo extends javax.swing.JFrame {
    //Archivo que guarda los combos creados
    private static final String ARCHIVO_COMBOS = "combos.dat";

    // Modelo que mostrará los productos agregados al combo
    private DefaultListModel<String> modeloLista = new DefaultListModel<>();

    // Lista temporal de productos del combo
    private ArrayList<Producto> productosCombo = new ArrayList<>();

    //Constructor
    public VentanaCrearCombo() {
        initComponents();
        
        //Modelo que mostrará los productos agregados al combo
        jList2.setModel(modeloLista);
        //Para cargar los productos disponibles 
        cargarProductosEnComboBox();
    }
        // Método que carga los productos registrados en el ComboBox
        private void cargarProductosEnComboBox() {

        ArrayList<Producto> productos = cargarProductos();
        //Limpiar el comboBox
        jComboBox1.removeAllItems();
            //Agregar los productos
            for (Producto producto : productos) {

                jComboBox1.addItem(producto.getNombre());

            }

        }
        // Método que carga los productos almacenados
        private ArrayList<Producto> cargarProductos() {

        ArrayList<Producto> productos = new ArrayList<>();

        File archivo = new File("productos.dat");

            if (!archivo.exists()) {

                return productos;

            }

            try {
                // Lee la lista de productos almacenados
                FileInputStream entrada = new FileInputStream(archivo);
                ObjectInputStream lector = new ObjectInputStream(entrada);

                productos = (ArrayList<Producto>) lector.readObject();

                lector.close();
                entrada.close();

            } catch (IOException | ClassNotFoundException e) {

                JOptionPane.showMessageDialog(this,
                    "Error al cargar los productos.");

            }

            return productos;

            }
        
        // Método que guarda la lista de combos en el archivo
        private void guardarCombos(ArrayList<Combo> combos) {

            try {
                //Guardar los combos
                FileOutputStream archivo = new FileOutputStream(ARCHIVO_COMBOS);
                ObjectOutputStream escritor = new ObjectOutputStream(archivo);

                escritor.writeObject(combos);

                escritor.close();
                archivo.close();

            } catch (IOException e) {

                JOptionPane.showMessageDialog(this,
                    "Error al guardar los combos.");

            }

        }
    // Método que carga los combos almacenados en el archivo 
    private ArrayList<Combo> cargarCombos() {

        ArrayList<Combo> combos = new ArrayList<>();

        File archivo = new File(ARCHIVO_COMBOS);

            if (!archivo.exists()) {

                 return combos;

            }

            try {

                FileInputStream entrada = new FileInputStream(archivo);
                ObjectInputStream lector = new ObjectInputStream(entrada);

                combos = (ArrayList<Combo>) lector.readObject();

                lector.close();
                entrada.close();

            } catch (IOException | ClassNotFoundException e) {

                JOptionPane.showMessageDialog(this,
                    "Error al cargar los combos.");

            }

             return combos;

        }   
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jButtonAgregar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jButtonGuardarCombo = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jList2 = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("FIDEBURGUESAS");

        jLabel2.setText("ID Combo");

        jLabel3.setText("Nombre");

        jLabel4.setText("Precio");

        jLabel5.setText("Producto");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jButtonAgregar.setText("Agregar");
        jButtonAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAgregarActionPerformed(evt);
            }
        });

        jLabel6.setText("Productos del combo");

        jButtonGuardarCombo.setText("Guardar combo");
        jButtonGuardarCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonGuardarComboActionPerformed(evt);
            }
        });

        jList2.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(jList2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(132, 132, 132)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel2)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel3)
                                .addComponent(jTextField2)
                                .addComponent(jLabel4)
                                .addComponent(jTextField3, javax.swing.GroupLayout.DEFAULT_SIZE, 134, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButtonAgregar))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(69, 69, 69)
                                .addComponent(jLabel6))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(114, 114, 114)
                        .addComponent(jButtonGuardarCombo)))
                .addContainerGap(125, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonAgregar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonGuardarCombo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    //Boton para agregar los combos
    private void jButtonAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAgregarActionPerformed
        String nombre = (String) jComboBox1.getSelectedItem();

        ArrayList<Producto> productos = cargarProductos();

             for (Producto producto : productos) {

                if (producto.getNombre().equals(nombre)) {

                 productosCombo.add(producto);

                    modeloLista.addElement(producto.getNombre());

                break;

                }

            }   
    }//GEN-LAST:event_jButtonAgregarActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed
    //Boton para guardar el combo
    private void jButtonGuardarComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonGuardarComboActionPerformed
    try {

        int idCombo = Integer.parseInt(jTextField1.getText());
        String nombre = jTextField2.getText();
        double precio = Double.parseDouble(jTextField3.getText());
        
                if (productosCombo.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Debe agregar al menos un producto al combo.");

            return;
        }

        Combo combo = new Combo(idCombo, nombre, precio);

        // Agregar todos los productos seleccionados al combo
        for (Producto producto : productosCombo) {

            combo.agregarProducto(producto);

        }

        ArrayList<Combo> combos = cargarCombos();

        combos.add(combo);

        guardarCombos(combos);

        JOptionPane.showMessageDialog(this,
                "Combo registrado correctamente.");

        // Limpiar los campos
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");

        productosCombo.clear();
        modeloLista.clear();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Ingrese datos válidos.");

    }


    }//GEN-LAST:event_jButtonGuardarComboActionPerformed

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
            java.util.logging.Logger.getLogger(VentanaCrearCombo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaCrearCombo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaCrearCombo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaCrearCombo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaCrearCombo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonAgregar;
    private javax.swing.JButton jButtonGuardarCombo;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JList<String> jList2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration//GEN-END:variables
}
