/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import AtencionAmbulatoria.Empleado;
import Empleados.Administrador;
import Empleados.Cajero;
import Empleados.Enfermero;
import Empleados.Medico;
import Empleados.Recepcionista;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class panelEmpleados extends javax.swing.JFrame {
    private AtencionAmbulatoria.Usuario usuarioActual;
    private Gestiones.SistemaGestion sistema;
    private DefaultTableModel modelo;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(panelEmpleados.class.getName());

  
    public panelEmpleados(Gestiones.SistemaGestion sistemaU, AtencionAmbulatoria.Usuario usuarioU) {
        initComponents();
        this.sistema = sistemaU;
        this.usuarioActual = usuarioU;
        this.modelo = new DefaultTableModel();
        modelo = new DefaultTableModel();
        modelo.addColumn("DNI");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Rol");
        modelo.addColumn("Teléfono");
        tablaempleados.setModel(modelo);

        rol.removeAllItems();
        rol.addItem("Medico");
        rol.addItem("Administrador");
        rol.addItem("Recepcionista");
        rol.addItem("Cajero");
        rol.addItem("Enfermero");
        especialidad.setVisible(false);

        llenarTabla();
    }

   
    

    private void llenarTabla() {
        modelo.setRowCount(0);
        
        Empleado[] lista = sistema.getGestionEmpleados().ver();
        
        for (int i = 0; i < lista.length; i++) {
            Empleado e = lista[i];
            
            String roll = e.getClass().getSimpleName();
            
            Object[] fila = {
                e.getDni(),
                e.getNombres(),
                e.getApellidos(),
                roll,
                e.getTelefono()
            };
            
            modelo.addRow(fila);
        }
    }
        
    private void limpiarCampos() {
        id.setText("");
        Dni.setText("");
        nombre.setText("");
        apellido.setText("");
        telefono.setText("");
        Email.setText("");
        especialidad.setText("");
        rol.setSelectedIndex(0);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buscar = new javax.swing.JButton();
        agregar = new javax.swing.JButton();
        modificar = new javax.swing.JButton();
        eliminar = new javax.swing.JButton();
        id = new javax.swing.JTextField();
        Dni = new javax.swing.JTextField();
        nombre = new javax.swing.JTextField();
        telefono = new javax.swing.JTextField();
        apellido = new javax.swing.JTextField();
        Email = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaempleados = new javax.swing.JTable();
        especialidad = new javax.swing.JTextField();
        rol = new javax.swing.JComboBox<>();
        volver = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        buscar.setText("Buscar");
        buscar.addActionListener(this::buscarActionPerformed);

        agregar.setText("Agregar");
        agregar.addActionListener(this::agregarActionPerformed);

        modificar.setText("Modificar");
        modificar.addActionListener(this::modificarActionPerformed);

        eliminar.setText("Eliminar");
        eliminar.addActionListener(this::eliminarActionPerformed);

        id.addActionListener(this::idActionPerformed);

        Dni.addActionListener(this::DniActionPerformed);

        nombre.addActionListener(this::nombreActionPerformed);

        telefono.addActionListener(this::telefonoActionPerformed);

        tablaempleados.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tablaempleados);

        especialidad.addActionListener(this::especialidadActionPerformed);

        rol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador" }));
        rol.addActionListener(this::rolActionPerformed);

        volver.setText("Volver Inicio");
        volver.addActionListener(this::volverActionPerformed);

        jLabel1.setText("BUSCAR EMPLEADO (DNI):");

        jLabel2.setText("AGREGAR EMPLEADO:");

        jLabel3.setText("DNI:");

        jLabel4.setText("NOMBRES:");

        jLabel5.setText("APELLIDOS:");

        jLabel6.setText("ROL:");

        jLabel7.setText("TELÉFONO:");

        jLabel8.setText("E-MAIL:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(66, 66, 66)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(82, 82, 82)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(buscar, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Dni, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(id, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(apellido, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(rol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(telefono, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel8)
                                        .addGap(72, 72, 72))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(30, 30, 30)
                                        .addComponent(modificar)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(29, 29, 29)
                                        .addComponent(agregar, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(10, 10, 10)
                                        .addComponent(Email, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(18, 18, 18)
                        .addComponent(especialidad, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(104, 104, 104)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(jLabel2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(volver)
                        .addGap(17, 17, 17))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 405, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 346, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(volver)
                .addGap(17, 17, 17))
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(buscar)
                .addGap(29, 29, 29)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(Dni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(nombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(apellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(rol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(especialidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(telefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(Email, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(52, 52, 52))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(agregar)
                    .addComponent(modificar)
                    .addComponent(eliminar))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idActionPerformed

    private void agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarActionPerformed
        String dni = this.Dni.getText();
        String nom = this.nombre.getText();
        String ape = this.apellido.getText();
        String telf = this.telefono.getText();
        String email = this.Email.getText();
        
        String crol = rol.getSelectedItem().toString();

        Empleado nuevo = null;

        switch (crol) {
            case "Medico":
                String esp = especialidad.getText(); 
                nuevo = new Medico(esp, email, dni, nom, ape, telf);
                break;
            case "Administrador":
                nuevo = new Administrador(email, dni, nom, ape, telf);
                break;
            case "Recepcionista":
                nuevo = new Recepcionista(email, dni, nom, ape, telf);
                break;
            case "Cajero":
                nuevo = new Cajero(email, dni, nom, ape, telf);
                break;
            case "Enfermero":
                nuevo = new Enfermero(email, dni, nom, ape, telf);
                break;
        }

        if (nuevo != null) {
            boolean seGuardo = sistema.getGestionEmpleados().agregar(nuevo);
            
            if (seGuardo) {
                
                JOptionPane.showMessageDialog(this, "Empleado guardado exitosamente.");
                
                llenarTabla(); 
                
                Dni.setText(""); nombre.setText(""); apellido.setText(""); telefono.setText(""); Email.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Error: La lista está llena.");
            }
        }
    
    }//GEN-LAST:event_agregarActionPerformed

    private void DniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DniActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DniActionPerformed

    private void nombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nombreActionPerformed

    private void rolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rolActionPerformed
        if (rol.getSelectedItem() == null) return; 
        
        String rolm = rol.getSelectedItem().toString();
        boolean esMedico = rolm.equals("Medico");
        
        especialidad.setVisible(esMedico);
        if (!esMedico) especialidad.setText("");
    }//GEN-LAST:event_rolActionPerformed

    
    
    
    
    private void telefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_telefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_telefonoActionPerformed

    private void especialidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_especialidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_especialidadActionPerformed

    private void buscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarActionPerformed
        String dniBusqueda = id.getText(); 
        
        if (dniBusqueda.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Escribe un DNI para buscar.");
            return;
        }

        Empleado encontrado = sistema.getGestionEmpleados().buscar(dniBusqueda);

        if (encontrado != null) {
            Dni.setText(encontrado.getDni());
            nombre.setText(encontrado.getNombres());
            apellido.setText(encontrado.getApellidos());
            telefono.setText(encontrado.getTelefono());
            Email.setText(encontrado.getEmail());
            
            String rolTexto = encontrado.getClass().getSimpleName(); 
            rol.setSelectedItem(rolTexto);
            
            if (encontrado instanceof Empleados.Medico) {
                especialidad.setText(((Empleados.Medico) encontrado).getEspecialidad());
                especialidad.setVisible(true);
            } else {
                especialidad.setVisible(false);
            }
            
            javax.swing.JOptionPane.showMessageDialog(this, "¡Empleado encontrado!");
            
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Empleado no encontrado.");
            limpiarCampos();
        }
        
    }//GEN-LAST:event_buscarActionPerformed

    private void modificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modificarActionPerformed
        String dniOriginal = id.getText();
        
        if (dniOriginal.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Primero busca al empleado usando el campo ID.");
            return;
        }

        String nuevoDni = Dni.getText();
        String nuevoNom = nombre.getText();
        String nuevoApe = apellido.getText();
        String nuevoTelf = telefono.getText();
        String nuevoEmail = Email.getText();
        String nuevoRol = rol.getSelectedItem().toString();
        
        
        Empleado nuevosDatos = null;
        
        switch (nuevoRol) {
            case "Medico":
                String esp = especialidad.getText();
                nuevosDatos = new Empleados.Medico(esp, nuevoEmail, nuevoDni, nuevoNom, nuevoApe, nuevoTelf);
                break;
            case "Administrador":
                nuevosDatos = new Empleados.Administrador(nuevoEmail, nuevoDni, nuevoNom, nuevoApe, nuevoTelf);
                break;
            case "Recepcionista":
                nuevosDatos = new Empleados.Recepcionista(nuevoEmail, nuevoDni, nuevoNom, nuevoApe, nuevoTelf);
                break;
            case "Cajero":
                nuevosDatos = new Empleados.Cajero(nuevoEmail, nuevoDni, nuevoNom, nuevoApe, nuevoTelf);
                break;
            case "Enfermero":
                nuevosDatos = new Empleados.Enfermero(nuevoEmail, nuevoDni, nuevoNom, nuevoApe, nuevoTelf);
                break;
        }

        if (nuevosDatos != null) {
            boolean exito = sistema.getGestionEmpleados().modificar(dniOriginal, nuevosDatos);
            
            if (exito) {
                javax.swing.JOptionPane.showMessageDialog(this, "Datos actualizados correctamente.");
                id.setText(nuevoDni);
                llenarTabla();
                limpiarCampos();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Error: No se encontró el empleado original.");
            }
        }
        
    }//GEN-LAST:event_modificarActionPerformed

    private void eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarActionPerformed
        String dniEliminar = id.getText();
        
        if (dniEliminar.isEmpty()) {
            dniEliminar = Dni.getText();
        }

        if (dniEliminar.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ingresa el DNI o ID para eliminar.");
            return;
        }

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "¿Seguro que deseas eliminar al empleado " + dniEliminar + "?");
        
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            boolean exito = sistema.getGestionEmpleados().eliminar(dniEliminar);
            
            if (exito) {
                javax.swing.JOptionPane.showMessageDialog(this, "Empleado eliminado.");
                llenarTabla(); 
                limpiarCampos();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Error: No se encontró ese DNI.");
            }
        }
    }//GEN-LAST:event_eliminarActionPerformed

    private void volverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverActionPerformed
        VentanaPrincipal menu = new VentanaPrincipal(usuarioActual);
        menu.setVisible(true);
        
        this.dispose();
        
    }//GEN-LAST:event_volverActionPerformed


  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Dni;
    private javax.swing.JTextField Email;
    private javax.swing.JButton agregar;
    private javax.swing.JTextField apellido;
    private javax.swing.JButton buscar;
    private javax.swing.JButton eliminar;
    private javax.swing.JTextField especialidad;
    private javax.swing.JTextField id;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton modificar;
    private javax.swing.JTextField nombre;
    private javax.swing.JComboBox<String> rol;
    private javax.swing.JTable tablaempleados;
    private javax.swing.JTextField telefono;
    private javax.swing.JButton volver;
    // End of variables declaration//GEN-END:variables
}
