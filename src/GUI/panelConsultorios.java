/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import AtencionAmbulatoria.Consultorio;
import AtencionAmbulatoria.Usuario;
import Gestiones.SistemaGestion;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class panelConsultorios extends javax.swing.JFrame {
    private SistemaGestion sistema;
    private DefaultTableModel modelo;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(panelConsultorios.class.getName());
    private Usuario usuarioActual;

    public panelConsultorios(SistemaGestion sistemaU, Usuario usuarioU) {
        initComponents();
        this.sistema = sistemaU;
        this.modelo = new DefaultTableModel();
        this.usuarioActual = usuarioU;
        estado.removeAllItems();
        estado.addItem("Disponible");
        estado.addItem("Ocupado");
        estado.addItem("Mantenimiento");
        
        modelo.addColumn("Código");
        modelo.addColumn("Especialidad");
        modelo.addColumn("Estado");
        tablaconsultorios.setModel(modelo);
        
        llenarTabla();
    }
    private void llenarTabla() {
        modelo.setRowCount(0); 
        
        Consultorio[] lista = sistema.getGestionConsultorios().ver();
        
        for (Consultorio c : lista) {
            if (c != null) {
                Object[] fila = {
                    c.getCodigo(),
                    c.getEspecialidad(),
                    c.getEstado()
                };
                modelo.addRow(fila);
            }
        }
    }
    
    private void limpiarCampos() {
        codigoB.setText("");
        codigo.setText("");
        especialidad.setText("");
        estado.setSelectedIndex(0);
    }
    
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        agregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaconsultorios = new javax.swing.JTable();
        buscar = new javax.swing.JButton();
        modificar = new javax.swing.JButton();
        eliminar = new javax.swing.JButton();
        codigoB = new javax.swing.JTextField();
        estado = new javax.swing.JComboBox<>();
        codigo = new javax.swing.JTextField();
        especialidad = new javax.swing.JTextField();
        volver = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        agregar.setText("Agregar");
        agregar.addActionListener(this::agregarActionPerformed);

        tablaconsultorios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablaconsultorios);

        buscar.setText("Buscar");
        buscar.addActionListener(this::buscarActionPerformed);

        modificar.setText("Modificar");
        modificar.addActionListener(this::modificarActionPerformed);

        eliminar.setText("Eliminar");
        eliminar.addActionListener(this::eliminarActionPerformed);

        codigoB.addActionListener(this::codigoBActionPerformed);

        estado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        codigo.addActionListener(this::codigoActionPerformed);

        volver.setText("Volver Inicio");
        volver.addActionListener(this::volverActionPerformed);

        jLabel1.setText("CÓDIGO:");

        jLabel2.setText("ESPECIALIDAD:");

        jLabel3.setText("BUSCAR POR CÓDIGO:");

        jLabel4.setText("AGREGAR CONSULTORIO:");

        jLabel5.setText("ESTADO:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(buscar)
                                    .addComponent(codigoB, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel4)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(modificar)
                                .addGap(18, 18, 18)
                                .addComponent(agregar))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel5))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(codigo, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(especialidad, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(estado, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18)
                        .addComponent(eliminar)))
                .addGap(100, 100, 100)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(volver)
                .addGap(43, 43, 43))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(39, 39, 39)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel1)
                                    .addComponent(codigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(especialidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(estado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(agregar)
                            .addComponent(modificar)
                            .addComponent(eliminar))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(codigoB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addComponent(buscar))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addComponent(volver)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarActionPerformed
        String codigoC = codigo.getText();
        String especialidadC = especialidad.getText();
        
        if (codigoC.isEmpty() || especialidadC.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            return;
        }
        
        if (estado.getSelectedItem() == null) return;
        String estadoB = estado.getSelectedItem().toString();

        Consultorio nuevo = new Consultorio(codigoC, especialidadC);
        nuevo.setEstado(estadoB);

        boolean exito = sistema.getGestionConsultorios().agregar(nuevo);
        
        if (exito) {
            JOptionPane.showMessageDialog(this, "Consultorio registrado.");
            llenarTabla();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Error: Código duplicado o lista llena.");
        }
        
        
    }//GEN-LAST:event_agregarActionPerformed

    private void codigoBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codigoBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_codigoBActionPerformed

    private void buscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarActionPerformed
        String codigoBuscar = codigoB.getText(); 
        
        if (codigoBuscar.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, escribe un código en el campo de búsqueda.");
            return;
        }

        AtencionAmbulatoria.Consultorio encontrado = sistema.getGestionConsultorios().buscar(codigoBuscar);
        
        if (encontrado != null) {
            
            codigo.setText(encontrado.getCodigo());
            especialidad.setText(encontrado.getEspecialidad());
            
            estado.setSelectedItem(encontrado.getEstado());
            
            javax.swing.JOptionPane.showMessageDialog(this, "¡Consultorio encontrado!");
            
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "No se encontró ningún consultorio con ese código.");
            limpiarCampos(); 
        }
    }//GEN-LAST:event_buscarActionPerformed

    private void modificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modificarActionPerformed
        String codigoOriginal = codigoB.getText();
        
        if (codigoOriginal.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero busque el consultorio.");
            return;
        }
        
        String nuevoCodigo = codigo.getText();
        String nuevaEsp = especialidad.getText();
        String nuevoEst = estado.getSelectedItem().toString();
        
        Consultorio nuevosDatos = new Consultorio(nuevoCodigo, nuevaEsp);
        nuevosDatos.setEstado(nuevoEst);
        
        boolean exito = sistema.getGestionConsultorios().modificar(codigoOriginal, nuevosDatos);
        
        if (exito) {
            JOptionPane.showMessageDialog(this, "Modificado correctamente.");
            codigoB.setText(nuevoCodigo); 
            llenarTabla();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Error al modificar.");
        }
    }//GEN-LAST:event_modificarActionPerformed

    private void eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarActionPerformed
        String codigoC = codigo.getText();
        
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar consultorio " + codigoC + "?");
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean exito = sistema.getGestionConsultorios().eliminar(codigoC);
            if (exito) {
                JOptionPane.showMessageDialog(this, "Eliminado.");
                llenarTabla();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar.");
            }
        }
    }//GEN-LAST:event_eliminarActionPerformed

    private void codigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_codigoActionPerformed

    private void volverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverActionPerformed
        VentanaPrincipal menu = new VentanaPrincipal(usuarioActual);
        menu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_volverActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton agregar;
    private javax.swing.JButton buscar;
    private javax.swing.JTextField codigo;
    private javax.swing.JTextField codigoB;
    private javax.swing.JButton eliminar;
    private javax.swing.JTextField especialidad;
    private javax.swing.JComboBox<String> estado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton modificar;
    private javax.swing.JTable tablaconsultorios;
    private javax.swing.JButton volver;
    // End of variables declaration//GEN-END:variables
}
