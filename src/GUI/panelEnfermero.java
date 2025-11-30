/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import AtencionAmbulatoria.Usuario;
import Generaciones.Cita;
import Gestiones.SistemaGestion;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class panelEnfermero extends javax.swing.JFrame {
    
    private SistemaGestion sistema;
    private Usuario usuarioActual;
    private DefaultTableModel modelo;
    
    private Cita citaSeleccionada;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(panelEnfermero.class.getName());

    public panelEnfermero(SistemaGestion sistema, Usuario usuario) {
        initComponents();
        this.sistema = sistema;
        this.usuarioActual = usuario;
        this.setLocationRelativeTo(null);
        
        configurarTabla();
        
        cargarPorEstado("Programada");
        lblEstadoViendo.setText("Viendo: PACIENTES POR INGRESAR");
        
        habilitarTriaje(false);
    }
    
    private void configurarTabla() {
        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Paciente");
        modelo.addColumn("Médico");
        modelo.addColumn("Estado");
        tablaEnfermeria.setModel(modelo);
    }
    
    private void cargarPorEstado(String estado) {
        modelo.setRowCount(0);
        
        citaSeleccionada = null;
        habilitarTriaje(false);
        labelPaciente.setText("");
        
        Cita[] lista = sistema.getGestionCitas().buscarCitasPorEstado(estado);
        
        for (Cita c : lista) {
            if (c != null) {
                modelo.addRow(new Object[]{
                    c.getCitaId(),
                    c.getPaciente().getNombres() + " " + c.getPaciente().getApellidos(),
                    c.getMedico().getApellidos(),
                    c.getEstado()
                });
            }
        }
    }
    
    private void habilitarTriaje(boolean activar) {
        labelPeso.setEnabled(activar);
        labelTalla.setEnabled(activar);
        labelPresion.setEnabled(activar);
        btnGuardarSignos.setEnabled(activar);
        txtPeso.setEnabled(activar);
        txtTalla.setEnabled(activar);
        txtPresion.setEnabled(activar);
        
        if (false) {
            labelPeso.setText(""); labelTalla.setText(""); labelPresion.setText("");
        }
    }                                      

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblEstadoViendo = new javax.swing.JLabel();
        tblPacientes = new javax.swing.JScrollPane();
        tablaEnfermeria = new javax.swing.JTable();
        labelPaciente = new javax.swing.JLabel();
        labelPeso = new javax.swing.JLabel();
        labelTalla = new javax.swing.JLabel();
        labelPresion = new javax.swing.JLabel();
        btnGuardarSignos = new javax.swing.JButton();
        btnCheckIn = new javax.swing.JButton();
        btnCheckOut = new javax.swing.JButton();
        txtPresion = new javax.swing.JTextField();
        txtTalla = new javax.swing.JTextField();
        txtPeso = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnVerAdmisionActionPerformed = new javax.swing.JButton();
        btnVerTriajeActionPerformed = new javax.swing.JButton();
        btnVerAltasActionPerformed = new javax.swing.JButton();
        botonVolver = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblEstadoViendo.setText("label");

        tablaEnfermeria.setModel(new javax.swing.table.DefaultTableModel(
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
        tablaEnfermeria.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaEnfermeriaMouseClicked(evt);
            }
        });
        tblPacientes.setViewportView(tablaEnfermeria);

        labelPaciente.setText("pacietne");

        labelPeso.setText("PESO:");

        labelTalla.setText("TALLA:");

        labelPresion.setText("PRESIÓN:");

        btnGuardarSignos.setText("GUARDAR SIGNOS");
        btnGuardarSignos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarSignosActionPerformed(evt);
            }
        });

        btnCheckIn.setText("CHECK-IN");
        btnCheckIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckInActionPerformed(evt);
            }
        });

        btnCheckOut.setText("CHECK-OUT");
        btnCheckOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckOutActionPerformed(evt);
            }
        });

        jLabel1.setText("ESTADO:");

        btnVerAdmisionActionPerformed.setText("VER ADMISIÓN");
        btnVerAdmisionActionPerformed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerAdmisionActionPerformedActionPerformed(evt);
            }
        });

        btnVerTriajeActionPerformed.setText("VER TRIAJE");
        btnVerTriajeActionPerformed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerTriajeActionPerformedActionPerformed(evt);
            }
        });

        btnVerAltasActionPerformed.setText("VER ALTAS");
        btnVerAltasActionPerformed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerAltasActionPerformedActionPerformed(evt);
            }
        });

        botonVolver.setText("VOLVER");
        botonVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonVolverActionPerformed(evt);
            }
        });

        jLabel2.setText("PACIENTE:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(botonVolver)
                        .addGap(44, 44, 44))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(25, 25, 25)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(labelPresion, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(labelPeso, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(labelTalla, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)))
                                    .addComponent(btnCheckIn))
                                .addGap(23, 23, 23)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(labelPaciente)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(btnVerAdmisionActionPerformed)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(lblEstadoViendo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(txtPeso)
                                            .addComponent(txtTalla)
                                            .addComponent(txtPresion, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(btnVerAltasActionPerformed)
                                            .addComponent(btnVerTriajeActionPerformed)))))
                            .addComponent(btnGuardarSignos)
                            .addComponent(btnCheckOut))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 65, Short.MAX_VALUE)))
                .addComponent(tblPacientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(tblPacientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEstadoViendo)
                            .addComponent(jLabel1))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(labelPaciente)
                            .addComponent(jLabel2))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtPeso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelPeso))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(labelTalla)
                            .addComponent(txtTalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtPresion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelPresion))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnCheckIn)
                            .addComponent(btnVerAdmisionActionPerformed))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnCheckOut)
                            .addComponent(btnVerTriajeActionPerformed))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnVerAltasActionPerformed)
                            .addComponent(btnGuardarSignos))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(botonVolver)))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonVolverActionPerformed
        VentanaPrincipal menu = new VentanaPrincipal(this.usuarioActual);
        menu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_botonVolverActionPerformed

    private void btnVerAltasActionPerformedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerAltasActionPerformedActionPerformed
        cargarPorEstado("Atendida");
        lblEstadoViendo.setText("Viendo: ALTAS (Salidas)");
        
        btnCheckIn.setEnabled(false);
        btnCheckOut.setEnabled(true);
    }//GEN-LAST:event_btnVerAltasActionPerformedActionPerformed

    private void btnVerTriajeActionPerformedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerTriajeActionPerformedActionPerformed
        cargarPorEstado("En sala");
        lblEstadoViendo.setText("Viendo: SALA DE ESPERA (Triaje)");
        habilitarTriaje(true);
        
        btnCheckIn.setEnabled(false);
        btnCheckOut.setEnabled(false);
    }//GEN-LAST:event_btnVerTriajeActionPerformedActionPerformed

    private void btnCheckInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckInActionPerformed
        if (citaSeleccionada != null && citaSeleccionada.getEstado().equals("Programada")) {
            int r = JOptionPane.showConfirmDialog(this, "¿Confirmar ingreso del paciente?");
            if (r == JOptionPane.YES_OPTION) {
                citaSeleccionada.setEstado("En sala");
                JOptionPane.showMessageDialog(this, "Paciente ingresado. Listo para Triaje.");
                cargarPorEstado("Programada"); 
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una cita Programada.");
        }
    }//GEN-LAST:event_btnCheckInActionPerformed

    private void limpiarCampos() {
        txtPeso.setText("");
        txtTalla.setText("");
        txtPresion.setText("");
        
        citaSeleccionada = null;
        
        habilitarTriaje(false);
        btnCheckIn.setEnabled(false);
        btnCheckOut.setEnabled(false);
    }
    
    private void btnGuardarSignosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarSignosActionPerformed
        if (citaSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un paciente.");
            return;
        }
        
        String signos = "Peso: " + txtPeso.getText() + " - Talla: " + txtTalla.getText() + " - PA: " + txtPresion.getText();
        
        citaSeleccionada.setSignosVitales(signos);
        citaSeleccionada.setTriajeCompletado(true);
        citaSeleccionada.setEstado("En sala");

        
        Generaciones.Consulta consulta = citaSeleccionada.getConsulta();
        
        if (consulta == null) {
            String idCons = "CON-" + System.currentTimeMillis();
            consulta = new Generaciones.Consulta(idCons, "", "", "", "En Proceso", 80.0);
            
            consulta.setCita(citaSeleccionada);
            citaSeleccionada.setConsulta(consulta);
        }
        
        consulta.setSignosVitales(signos);

        sistema.getGestionConsultas().agregar(consulta);
        citaSeleccionada.getPaciente().getHistoria().agregar(consulta);
        
        JOptionPane.showMessageDialog(this, "Triaje completado. Paciente listo para el médico.");
        
        limpiarCampos();
        habilitarTriaje(false);
        cargarPorEstado("Programada");
    }//GEN-LAST:event_btnGuardarSignosActionPerformed

    private void btnCheckOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckOutActionPerformed
        if (citaSeleccionada != null && citaSeleccionada.getEstado().equals("Atendida")) {
            int r = JOptionPane.showConfirmDialog(this, "¿Confirmar salida del paciente?");
            if (r == JOptionPane.YES_OPTION) {
                citaSeleccionada.setEstado("Finalizada");
                JOptionPane.showMessageDialog(this, "Alta registrada.");
                cargarPorEstado("Atendida"); 
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un paciente Atendido.");
        }
    }//GEN-LAST:event_btnCheckOutActionPerformed

    private void tablaEnfermeriaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaEnfermeriaMouseClicked
        int fila = tablaEnfermeria.getSelectedRow();
        if (fila >= 0) {
            String idCita = tablaEnfermeria.getValueAt(fila, 0).toString();
            this.citaSeleccionada = sistema.getGestionCitas().buscar(idCita);
            
            labelPaciente.setText(citaSeleccionada.getPaciente().getNombres());
            
            if (citaSeleccionada.getEstado().equals("En sala")) {
                habilitarTriaje(true);
                
                if (citaSeleccionada.getSignosVitales() != null) {
                }
            } else {
                habilitarTriaje(false);
            }
        }
    }//GEN-LAST:event_tablaEnfermeriaMouseClicked

    private void btnVerAdmisionActionPerformedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerAdmisionActionPerformedActionPerformed
        lblEstadoViendo.setText("Viendo: ADMISIÓN (Llegadas)");
        
        cargarPorEstado("Programada");
        
        btnCheckIn.setEnabled(true);
        btnGuardarSignos.setEnabled(false);
        btnCheckOut.setEnabled(false);
        
        habilitarTriaje(false);
    }//GEN-LAST:event_btnVerAdmisionActionPerformedActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonVolver;
    private javax.swing.JButton btnCheckIn;
    private javax.swing.JButton btnCheckOut;
    private javax.swing.JButton btnGuardarSignos;
    private javax.swing.JButton btnVerAdmisionActionPerformed;
    private javax.swing.JButton btnVerAltasActionPerformed;
    private javax.swing.JButton btnVerTriajeActionPerformed;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel labelPaciente;
    private javax.swing.JLabel labelPeso;
    private javax.swing.JLabel labelPresion;
    private javax.swing.JLabel labelTalla;
    private javax.swing.JLabel lblEstadoViendo;
    private javax.swing.JTable tablaEnfermeria;
    private javax.swing.JScrollPane tblPacientes;
    private javax.swing.JTextField txtPeso;
    private javax.swing.JTextField txtPresion;
    private javax.swing.JTextField txtTalla;
    // End of variables declaration//GEN-END:variables

}