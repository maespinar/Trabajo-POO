/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import AtencionAmbulatoria.Usuario;
import Empleados.Cajero;
import Generaciones.Consulta;
import Generaciones.Factura;
import Gestiones.SistemaGestion;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class panelCaja extends javax.swing.JFrame {
    private SistemaGestion sistema;
    private Usuario usuarioCajero;
    private DefaultTableModel modelo;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(panelCaja.class.getName());

    public panelCaja(SistemaGestion sistemaU, Usuario usuarioU) {
        initComponents();
        this.sistema = sistemaU;
        this.usuarioCajero = usuarioU;
        this.setLocationRelativeTo(null);
        Mpago.removeAllItems();       
        Mpago.addItem("Efectivo");    
        Mpago.addItem("Tarjeta");     
        configurarTabla();
        
    }

    private void configurarTabla() {
        modelo = new DefaultTableModel();
        modelo.addColumn("ID Consulta");
        modelo.addColumn("Médico");
        modelo.addColumn("Monto Total");
        tablaCobros.setModel(modelo);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Dni = new javax.swing.JTextField();
        Buscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaCobros = new javax.swing.JTable();
        Mpago = new javax.swing.JComboBox<>();
        Cobrar = new javax.swing.JButton();
        Volver = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Dni.addActionListener(this::DniActionPerformed);

        Buscar.setText("Buscar");
        Buscar.addActionListener(this::BuscarActionPerformed);

        tablaCobros.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaCobros);

        Mpago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        Cobrar.setText("Cobrar");
        Cobrar.addActionListener(this::CobrarActionPerformed);

        Volver.setText("Volver Inicio");
        Volver.addActionListener(this::VolverActionPerformed);

        jLabel1.setText("BUSCAR PACIENTE POR DNI:");

        jLabel2.setText("MÉTODO DE PAGO:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(30, 30, 30)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(159, 159, 159)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(Buscar)
                                        .addComponent(Cobrar)))
                                .addComponent(Mpago, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addGap(40, 40, 40)
                            .addComponent(Dni, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(79, 79, 79)
                            .addComponent(jLabel1)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(jLabel2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 83, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 437, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(Volver)
                .addGap(32, 32, 32))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(Dni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(7, 7, 7)
                        .addComponent(Buscar)
                        .addGap(42, 42, 42)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(Mpago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Cobrar)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Volver)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void DniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DniActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DniActionPerformed

    private void VolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VolverActionPerformed
        new VentanaPrincipal(usuarioCajero).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_VolverActionPerformed

    private void cargarPendientes() {
        String dni = Dni.getText(); 
        
        modelo.setRowCount(0);
        
        Consulta[] pendientes = sistema.getGestionConsultas().buscarPendientesDePago(dni);
        
        Cajero cajeroLogueado = (Cajero) usuarioCajero.getEmpleado();

        for (Consulta c : pendientes) {
            if (c != null) {
                double total = cajeroLogueado.calcularTotal(c);
                
                modelo.addRow(new Object[]{
                    c.getIdConsulta(),
                    c.getCita().getMedico().getApellidos(),
                    "S/. " + total
                });
            }
        }
    }
    
    private void BuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BuscarActionPerformed
        if (Dni.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese DNI.");
            return;
        }
        
        cargarPendientes();
        
        if (modelo.getRowCount() == 0) {
             JOptionPane.showMessageDialog(this, "No hay pagos pendientes.");
        }
    }//GEN-LAST:event_BuscarActionPerformed

    private void CobrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CobrarActionPerformed
        int fila = tablaCobros.getSelectedRow();
        
        if (fila >= 0) {
            String idConsulta = tablaCobros.getValueAt(fila, 0).toString();
            Consulta consultaACobrar = sistema.getGestionConsultas().buscar(idConsulta);
            
            if (consultaACobrar != null) {
                String metodo = Mpago.getSelectedItem().toString();
                Cajero cajeroLogueado = (Cajero) usuarioCajero.getEmpleado();
                
                cajeroLogueado.generarFactura(consultaACobrar, metodo);
                
                javax.swing.JOptionPane.showMessageDialog(this, "¡Pago registrado exitosamente!");
                
                cargarPendientes(); 
                
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Seleccione una consulta.");
        }
    }//GEN-LAST:event_CobrarActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Buscar;
    private javax.swing.JButton Cobrar;
    private javax.swing.JTextField Dni;
    private javax.swing.JComboBox<String> Mpago;
    private javax.swing.JButton Volver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaCobros;
    // End of variables declaration//GEN-END:variables
}
