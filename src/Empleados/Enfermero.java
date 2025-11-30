/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

import AtencionAmbulatoria.Empleado;
import Gestiones.GestionCita;
import Gestiones.GestionConsulta;

public class Enfermero extends Empleado{
    public static GestionCita gestionCitas;
    public static GestionConsulta gestionConsultas;

    public Enfermero(String email, String dni, String nombres, String apellidos, String telefono) {
        super(email, dni, nombres, apellidos, telefono);
    }

    
    
    
    

   
    
    
    public void registrarSignosVitales(){
        
    }
}
