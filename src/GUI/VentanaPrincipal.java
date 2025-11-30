/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import AtencionAmbulatoria.Usuario;

public class VentanaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());
    private Usuario usuarioactual;

    public VentanaPrincipal(Usuario usuariologueado) {
        initComponents();
        this.usuarioactual = usuariologueado;
        this.setTitle("Sistema Clínica - Usuario: " + usuarioactual.getUsername() + " [" + usuarioactual.getRol() + "]");
        permisos();
    }

    private void permisos(){
        String rol = usuarioactual.getRol();
        panelempleados.setEnabled(false);      
        panelconsultorios.setEnabled(false);  
        
        panelagenda.setVisible(false);        
        
        gestionpacientes.setEnabled(false);    
        gestioncitas.setEnabled(false);       
        panelEnfermeria.setEnabled(false);
        panelCaja.setEnabled(false);
        jMenu2.setEnabled(false);
        panelusuarios.setEnabled(false);
        
       
        switch (rol) {
            
            case "Administrador":
                panelempleados.setEnabled(true);
                panelconsultorios.setEnabled(true);
                jMenu2.setEnabled(true);
                panelusuarios.setEnabled(true);
                break;

            case "Medico":
                panelagenda.setVisible(true); 
                break;

            case "Recepcionista":
                gestionpacientes.setEnabled(true);  
                gestioncitas.setEnabled(true);       
                panelconsultorios.setEnabled(true);  
                break;

            case "Cajero":
                panelCaja.setEnabled(true);
                break;
                
            case "Enfermero":
                panelEnfermeria.setEnabled(true);
                break;
        }
        
    }
                
        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cerrarsesion = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jMenuBar2 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        panelconsultorios = new javax.swing.JMenuItem();
        panelempleados = new javax.swing.JMenuItem();
        panelusuarios = new javax.swing.JMenuItem();
        panelagenda = new javax.swing.JMenuItem();
        gestionpacientes = new javax.swing.JMenuItem();
        gestioncitas = new javax.swing.JMenuItem();
        panelEnfermeria = new javax.swing.JMenuItem();
        panelCaja = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        IngresosRep = new javax.swing.JMenuItem();
        ConsultorioRep = new javax.swing.JMenuItem();
        ProductividadRep = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cerrarsesion.setText("Cerrar Sesion");
        cerrarsesion.addActionListener(this::cerrarsesionActionPerformed);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/logo.png"))); // NOI18N

        jMenu1.setText("Gestiones");

        panelconsultorios.setText("Gestiones Consultorios");
        panelconsultorios.addActionListener(this::panelconsultoriosActionPerformed);
        jMenu1.add(panelconsultorios);

        panelempleados.setText("Gestiones Empleados");
        panelempleados.addActionListener(this::panelempleadosActionPerformed);
        jMenu1.add(panelempleados);

        panelusuarios.setText("Gestion Usuarios");
        panelusuarios.addActionListener(this::panelusuariosActionPerformed);
        jMenu1.add(panelusuarios);

        panelagenda.setText("Mi Agenda");
        panelagenda.addActionListener(this::panelagendaActionPerformed);
        jMenu1.add(panelagenda);

        gestionpacientes.setText("Gestion Pacientes");
        gestionpacientes.addActionListener(this::gestionpacientesActionPerformed);
        jMenu1.add(gestionpacientes);

        gestioncitas.setText("Gestion Citas");
        gestioncitas.addActionListener(this::gestioncitasActionPerformed);
        jMenu1.add(gestioncitas);

        panelEnfermeria.setText("Enfermeria");
        panelEnfermeria.addActionListener(this::panelEnfermeriaActionPerformed);
        jMenu1.add(panelEnfermeria);

        panelCaja.setText("Caja");
        panelCaja.addActionListener(this::panelCajaActionPerformed);
        jMenu1.add(panelCaja);

        jMenuBar2.add(jMenu1);

        jMenu2.setText("Reportes");

        IngresosRep.setText("Ingresos Totales");
        IngresosRep.addActionListener(this::IngresosRepActionPerformed);
        jMenu2.add(IngresosRep);

        ConsultorioRep.setText("Estado de Consultorios");
        ConsultorioRep.addActionListener(this::ConsultorioRepActionPerformed);
        jMenu2.add(ConsultorioRep);

        ProductividadRep.setText("Productividad Medicos");
        ProductividadRep.addActionListener(this::ProductividadRepActionPerformed);
        jMenu2.add(ProductividadRep);

        jMenuBar2.add(jMenu2);

        setJMenuBar(jMenuBar2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(526, Short.MAX_VALUE)
                .addComponent(cerrarsesion)
                .addGap(26, 26, 26))
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addComponent(cerrarsesion)
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void panelempleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_panelempleadosActionPerformed
        panelEmpleados nuevopanelE = new panelEmpleados(GUI.login.sistema, usuarioactual);
        nuevopanelE.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_panelempleadosActionPerformed

    private void panelconsultoriosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_panelconsultoriosActionPerformed
        panelConsultorios ventana = new panelConsultorios(GUI.login.sistema, usuarioactual);
        ventana.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_panelconsultoriosActionPerformed

    private void panelagendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_panelagendaActionPerformed
        panelAgenda agenda = new panelAgenda(GUI.login.sistema, usuarioactual);
        agenda.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_panelagendaActionPerformed

    private void gestioncitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gestioncitasActionPerformed
        panelCitas ventana = new panelCitas(GUI.login.sistema, usuarioactual);       
        ventana.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_gestioncitasActionPerformed

    private void cerrarsesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cerrarsesionActionPerformed
        int resp = javax.swing.JOptionPane.showConfirmDialog(this, "¿Seguro que desea salir?", "Cerrar Sesión", javax.swing.JOptionPane.YES_NO_OPTION);
    
        if (resp == javax.swing.JOptionPane.YES_OPTION) {
        new GUI.login().setVisible(true);
        
        this.dispose();
    }
        
    }//GEN-LAST:event_cerrarsesionActionPerformed

    private void gestionpacientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gestionpacientesActionPerformed
        panelPacientes ventana = new panelPacientes(GUI.login.sistema, usuarioactual);      
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_gestionpacientesActionPerformed

    private void panelEnfermeriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_panelEnfermeriaActionPerformed
        panelEnfermero ventana = new panelEnfermero(GUI.login.sistema, usuarioactual);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_panelEnfermeriaActionPerformed

    private void panelCajaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_panelCajaActionPerformed
        panelCaja ventana = new panelCaja(GUI.login.sistema, usuarioactual);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_panelCajaActionPerformed

    private void IngresosRepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IngresosRepActionPerformed
        Empleados.Administrador admin = (Empleados.Administrador) usuarioactual.getEmpleado();
        String texto = admin.GenerarReporteIngresos();
        
        new VisorReportes("Reporte Financiero", texto).setVisible(true);
        
    }//GEN-LAST:event_IngresosRepActionPerformed

    private void ConsultorioRepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConsultorioRepActionPerformed
        Empleados.Administrador admin = (Empleados.Administrador) usuarioactual.getEmpleado();
        String reporte = admin.GenerarReporteConsultorios();
        
        javax.swing.JTextArea area = new javax.swing.JTextArea(reporte);
        area.setRows(15);
        area.setColumns(40);
        area.setEditable(false); 
        
        javax.swing.JOptionPane.showMessageDialog(this, new javax.swing.JScrollPane(area));
    }//GEN-LAST:event_ConsultorioRepActionPerformed

    private void ProductividadRepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProductividadRepActionPerformed
        Empleados.Administrador admin = (Empleados.Administrador) usuarioactual.getEmpleado();
        String reporte = admin.GenerarReporteMedicos();
        
        javax.swing.JTextArea area = new javax.swing.JTextArea(reporte);
        area.setRows(15);
        area.setColumns(40);
        area.setEditable(false);
        
        javax.swing.JOptionPane.showMessageDialog(this, new javax.swing.JScrollPane(area));
    }//GEN-LAST:event_ProductividadRepActionPerformed

    private void panelusuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_panelusuariosActionPerformed
        panelUsuarios ventana = new panelUsuarios(GUI.login.sistema, usuarioactual);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_panelusuariosActionPerformed


   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem ConsultorioRep;
    private javax.swing.JMenuItem IngresosRep;
    private javax.swing.JMenuItem ProductividadRep;
    private javax.swing.JButton cerrarsesion;
    private javax.swing.JMenuItem gestioncitas;
    private javax.swing.JMenuItem gestionpacientes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JMenuItem panelCaja;
    private javax.swing.JMenuItem panelEnfermeria;
    private javax.swing.JMenuItem panelagenda;
    private javax.swing.JMenuItem panelconsultorios;
    private javax.swing.JMenuItem panelempleados;
    private javax.swing.JMenuItem panelusuarios;
    // End of variables declaration//GEN-END:variables
}
