/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import Generaciones.Consulta;
import Interfaces.Gestiones;


public class GestionConsulta implements Gestiones<Consulta>{
    private Consulta [] consultas;
    private int cantidadConsul;

    public GestionConsulta() {
        consultas = new Consulta[30];
        cantidadConsul = 0;   
    }

    @Override
    public boolean agregar(Consulta c) {
        if(cantidadConsul<consultas.length){
            consultas[cantidadConsul] = c;
            cantidadConsul++;
            return true;
        }
        return false;   
    }

    
    @Override
    public boolean modificar(String idConsultaO, Consulta nuevosDatos) {
        for (int i=0; i<cantidadConsul; i++) {                      
            if (consultas[i].getIdConsulta().equals(idConsultaO)) {
                consultas[i].setMotivoC(nuevosDatos.getMotivoC());
                consultas[i].setDiagnostico(nuevosDatos.getDiagnostico());
                consultas[i].setPlan(nuevosDatos.getPlan());               
                return true; 
            }
        }
        return false; 
    }
    
   
    @Override
    public boolean eliminar(String idconsulta) {
        for (int i=0; i<cantidadConsul; i++){
            if (consultas[i].getIdConsulta().equals(idconsulta)){
                for (int j=i; j<cantidadConsul-1; ++j){
                    consultas[j] = consultas[j+1];
                }
                consultas[cantidadConsul-1] = null;
                cantidadConsul--;               
                return true;
            }
        }            
        return false;
    }

    
    
    
    @Override
    public Consulta buscar(String id) {
        for (int i = 0; i < cantidadConsul; i++) {
            if (consultas[i].getIdConsulta().equals(id)) {
                return consultas[i];
            }
        }
        return null;
    }

    @Override
    public Consulta[] ver() {
        Consulta[] listaReal = new Consulta[cantidadConsul];
        System.arraycopy(consultas, 0, listaReal, 0, cantidadConsul);
        return listaReal;
    }
    
    public Consulta[] buscarPendientesDePago(String dniPaciente) {
        int contador = 0;
        
        for (int i = 0; i < cantidadConsul; i++) {
            if (consultas[i].getCita().getPaciente().getDni().equals(dniPaciente) && 
                (consultas[i].getEstado().equals("Cerrada") || consultas[i].getEstado().equals("Cerrado"))) {
                contador++;
            }
        }
        
        Consulta[] pendientes = new Consulta[contador];
        int index = 0;
        for (int i = 0; i < cantidadConsul; i++) {
            if (consultas[i].getCita().getPaciente().getDni().equals(dniPaciente) && 
                (consultas[i].getEstado().equals("Cerrada") || consultas[i].getEstado().equals("Cerrado"))) {
                pendientes[index] = consultas[i];
                index++;
            }
        }
        return pendientes;
    }
        


    public Consulta[] getConsultas() {
        return consultas;
    }

    public void setConsultas(Consulta[] consultas) {
        this.consultas = consultas;
    }

    public int getCantidadConsul() {
        return cantidadConsul;
    }

    public void setCantidadConsul(int cantidadConsul) {
        this.cantidadConsul = cantidadConsul;
    }
    
}