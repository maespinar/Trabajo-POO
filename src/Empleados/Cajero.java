/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

import AtencionAmbulatoria.Empleado;
import Generaciones.Consulta;
import Generaciones.Orden;
import Gestiones.GestionConsulta;
import Gestiones.GestionFactura;

public class Cajero extends Empleado {
   public static GestionFactura gestionFactura;
   public static GestionConsulta gestionConsulta;

    public Cajero(String email, String dni, String nombres, String apellidos, String telefono) {
        super(email, dni, nombres, apellidos, telefono);   
    }

    
    public double calcularTotal(Consulta consulta){
        double total = consulta.getCosto();
        Orden[] ordenes = consulta.getOrdenes();
        
        if (ordenes != null) {
            for (int i=0; i<consulta.getNumOrdenes(); i++) {
                total += ordenes[i].getCosto(); 
            }
        }       
        return total;
    }

    
    public void generarFactura(Consulta consulta, String metodoPago){
        double monto = this.calcularTotal(consulta);
        
        int num = Cajero.gestionFactura.getCantidadFac() + 1;
        String numeroFact = "FAC-" + num;
        String fecha = new java.util.Date().toString();
        String desc = "Pago Consulta - Paciente: " + consulta.getCita().getPaciente().getNombres();
        
        Generaciones.Factura nueva = new Generaciones.Factura(numeroFact, fecha, metodoPago, monto, desc);
        
        Cajero.gestionFactura.agregar(nueva);
        
        consulta.setEstado("Pagada");
    }

    
    
    
    
    
    
    
    
    
    
    
    public static GestionFactura getGestionFactura() {
        return gestionFactura;
    }

    public static void setGestionFactura(GestionFactura gestionFactura) {
        Cajero.gestionFactura = gestionFactura;
    }

    public static GestionConsulta getGestionConsulta() {
        return gestionConsulta;
    }

    public static void setGestionConsulta(GestionConsulta gestionConsulta) {
        Cajero.gestionConsulta = gestionConsulta;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
        
    
}
