/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

import AtencionAmbulatoria.Empleado;
import Gestiones.GestionCita;
import Gestiones.GestionConsultorio;
import Gestiones.GestionEmpleado;
import Gestiones.GestionPaciente;

public class Recepcionista extends Empleado {
    
    public static GestionPaciente gestionPaciente;
    public static GestionCita gestionCita;
    public static GestionEmpleado gestionEmpleado;
    public static GestionConsultorio gestionConsultorio;

    public Recepcionista(String email, String dni, String nombres, String apellidos, String telefono) {
        super(email, dni, nombres, apellidos, telefono);
    }
    
    
    
    
    
    
}
