/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import Generaciones.Cita;
import Interfaces.Gestiones;

public class GestionCita implements Gestiones<Cita>{
    private Cita [] citas;
    private int cantidadCit;
    

    public GestionCita() {
        citas = new Cita[30];
        cantidadCit = 0;
    }

    
    public Generaciones.Cita[] buscarCitasPorEstado(String estadoBuscado) {
        int contador = 0;
        for(int i=0; i<cantidadCit; i++) {
            if (citas[i].getEstado().equals(estadoBuscado)) {
                contador++;
            }
        }
        Generaciones.Cita[] lista = new Generaciones.Cita[contador];
        int index = 0;
        for(int i=0; i<cantidadCit; i++) {
            if (citas[i].getEstado().equals(estadoBuscado)) {
                lista[index] = citas[i];
                index++;
            }
        }
        return lista;
    }
    
    
    @Override
    public boolean agregar(Cita c) {
        if(cantidadCit<citas.length){
            citas[cantidadCit] = c;
            cantidadCit++;
            return true;
        }
        return false;   
    }

    @Override
    public boolean modificar(String idCita, Cita nuevosDatos) {
        for (int i=0; i<cantidadCit; i++){ 
            if (citas[i].getCitaId().equals(idCita)) {
                citas[i].setConsultorio(nuevosDatos.getConsultorio());
                citas[i].setEstado(nuevosDatos.getEstado());
                citas[i].setFecha(nuevosDatos.getFecha());
                citas[i].setModalidad(nuevosDatos.getModalidad());  
                return true;
            }
        }                     
        return false;
    }

    
    @Override
    public boolean eliminar(String idCita) {       
        for (int i=0; i<cantidadCit; i++){
            if (citas[i].getCitaId().equals(idCita)){
                for (int j=i; j<cantidadCit-1; ++j){
                    citas[j] = citas[j+1];
                }
                citas[cantidadCit-1] = null;
                cantidadCit--;               
                return true;
            }
        }            
        return false;
    
    }

    
    
    @Override
    public Cita buscar(String id) {
        for (int i = 0; i < cantidadCit; i++) {
            if (citas[i].getCitaId().equals(id)) {
                return citas[i];
            }
        }
        return null;

    }

    public Cita[] buscarPorMedico(String dniMedico) {
        int contador = 0;
        
        for(int i=0; i<cantidadCit; i++) {
            if (citas[i].getMedico().getDni().equals(dniMedico) && 
                citas[i].getEstado().equals("Programada") || citas[i].getEstado().equals("En sala")){
                contador++;
            }
        }
        Cita[] miAgenda = new Cita[contador];
        int index = 0;
        
        for(int i=0; i<cantidadCit; i++) {
            if (citas[i].getMedico().getDni().equals(dniMedico) && 
                citas[i].getEstado().equals("Programada") || citas[i].getEstado().equals("En sala")){
                miAgenda[index] = citas[i];
                index++;
            }
        }
        return miAgenda;
    }
       
    
    
    @Override
    public Cita[] ver(){
        Cita[] listaReal = new Cita[cantidadCit];
        for (int i = 0; i < cantidadCit; i++) {
            listaReal[i] = citas[i];
        }
        return listaReal;
    }
    
    
    
    
    

    
 
   
}

