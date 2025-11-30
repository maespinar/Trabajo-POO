/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

import AtencionAmbulatoria.Consultorio;
import AtencionAmbulatoria.Empleado;
import Gestiones.GestionConsulta;
import Gestiones.GestionConsultorio;
import Gestiones.GestionEmpleado;

public class Administrador extends Empleado{
    
    public static GestionEmpleado gestionEmpleado;
    public static GestionConsultorio gestionConsultorio;
    public static GestionConsulta gestionConsulta;

    public Administrador(String email, String dni, String nombres, String apellidos, String telefono) {
        super(email, dni, nombres, apellidos, telefono);       
    }


    public String GenerarReporteIngresos() {
        double sumaTotal = 0;
        
        Generaciones.Consulta[] lista = gestionConsulta.ver();
        
        for (int i = 0; i < lista.length; i++) {
            Generaciones.Consulta c = lista[i];
            
            if (c != null) {
                 if (c.getEstado().equals("Pagada")) {
                     sumaTotal = sumaTotal + c.calcularTotalConsulta();
                 }
            }
        }

        return "INGRESOS TOTALES DE LA CLÍNICA: S/. " + sumaTotal;
    }
   
    
    
    
    public String GenerarReporteConsultorios() {
        String reporte = "=== ESTADO DE CONSULTORIOS ===\n\n";
        
        AtencionAmbulatoria.Consultorio[] lista = gestionConsultorio.ver();
        
        int libres = 0;
        int ocupados = 0;
        int mant = 0;
        
        for (int i=0; i<lista.length; i++) {
            AtencionAmbulatoria.Consultorio c = lista[i];
            if (c != null) {
                reporte = reporte + "- " + c.getCodigo() + ": " + c.getEstado() + "\n";
                
                if(c.getEstado().equals("Disponible")) libres++;
                if(c.getEstado().equals("Ocupado")) ocupados++;
                if(c.getEstado().equals("Mantenimiento")) mant++;
            }
        }
        
        reporte = reporte + "\nRESUMEN:\nDisponibles: " + libres + "\nOcupados: " + ocupados + "\nMantenimiento: " + mant;
        return reporte;
    }
    
    
    
    
    public String GenerarReporteMedicos() {
        String reporte = "=== PRODUCTIVIDAD MÉDICA ===\n\n";
        
        AtencionAmbulatoria.Empleado[] emps = gestionEmpleado.ver();
        Generaciones.Consulta[] consultas = gestionConsulta.ver();
        
        for (int i=0; i<emps.length; i++) {
            AtencionAmbulatoria.Empleado e = emps[i];
            
            if (e instanceof Medico) {
                int contador = 0;
                
                for (int j=0; j<consultas.length; j++) {
                    Generaciones.Consulta c = consultas[j];
                    if (c != null && c.getCita().getMedico().getDni().equals(e.getDni())) {
                        contador++;
                    }
                }
                reporte = reporte + "Dr. " + e.getApellidos() + ": " + contador + " consultas.\n";
            }
        }
        return reporte;
    }
    
    
    
    
    
    public boolean crearEmpleados(Empleado nuevoE){      
        return gestionEmpleado.agregar(nuevoE);
    }
    
    public boolean modificarEmpleado(String dni, Empleado nuevosDatos){
        return gestionEmpleado.modificar(dni, nuevosDatos);
    }
    
    public boolean eliminarEmpleado(String dni){
        return gestionEmpleado.eliminar(dni);
    }
    
    public boolean agregarConsultorio(Consultorio nuevo){
        return gestionConsultorio.agregar(nuevo);
    }
    
    public boolean modificarConsultorio(String codigo, Consultorio nuevoDatos){
        return gestionConsultorio.modificar(codigo, nuevoDatos);
    }
    
    public boolean eliminarConsultorio(String codigo){
        return gestionConsultorio.eliminar(codigo);
    }
    
    
}
    
    
    

