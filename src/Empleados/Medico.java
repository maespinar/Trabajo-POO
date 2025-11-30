/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

import AtencionAmbulatoria.Empleado;
import Gestiones.GestionConsulta;

public class Medico extends Empleado{
    
    private String especialidad;
    public static GestionConsulta gestionConsulta;
    
    public Medico(String especialidad, String email, String dni, String nombres, String apellidos, String telefono) {
        super(email, dni, nombres, apellidos, telefono);
        this.especialidad = especialidad;
    }

  

  

    public void atenderConsulta(){
        
    }
    
    
    
    
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    
    
}
