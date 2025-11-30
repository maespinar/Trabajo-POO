/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import AtencionAmbulatoria.Paciente;
import Interfaces.Gestiones;

public class GestionPaciente implements Gestiones<Paciente> {
    private Paciente [] pacientes;
    private int cantidadPac;

    public GestionPaciente() {
        pacientes = new Paciente[50];
        cantidadPac = 0;
    }

    
    
    @Override
    public boolean agregar(Paciente p) {
        if(cantidadPac<pacientes.length){
            pacientes[cantidadPac] = p;
            cantidadPac++;
            return true;
        }
        return false;
    }

    @Override
    public boolean modificar(String dniO, Paciente nuevosDatos) {
        for (int i = 0; i < cantidadPac; i++) {
            if (pacientes[i].getDni().equals(dniO)) {
                pacientes[i] = nuevosDatos;      
                return true; 
            }
        }
        return false; 
    }
    

    @Override
    public boolean eliminar(String dniE) {
        for (int i=0; i<cantidadPac; i++){
            if (pacientes[i].getDni().equals(dniE)){
                for (int j=i; j<cantidadPac-1; ++j){
                    pacientes[j] = pacientes[j+1];
                }
                pacientes[cantidadPac-1] = null;
                cantidadPac--;
                
                return true;
            }
        }            
        return false;
    }

    
    
    @Override
    public Paciente buscar(String dni) {
        for (int i = 0; i < cantidadPac; i++) {
            if (pacientes[i].getDni().equals(dni)) {
                return pacientes[i];
            }
        }
        return null;
    }

    @Override
    public Paciente[] ver() {
        AtencionAmbulatoria.Paciente[] listaReal = new AtencionAmbulatoria.Paciente[cantidadPac];
        System.arraycopy(pacientes, 0, listaReal, 0, cantidadPac);
        return listaReal;
    }
    
    
    
    
   
    
    
}
