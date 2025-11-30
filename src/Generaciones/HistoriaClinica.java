/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Generaciones;

import AtencionAmbulatoria.Paciente;
import Interfaces.Gestiones;

public class HistoriaClinica implements Gestiones<Consulta>{
    private Paciente paciente;
    private Consulta [] consultas;
    private int cantidadCon;
    
    public HistoriaClinica(Paciente paciente){
        this.paciente = paciente;
        this.consultas = new Consulta[10];
        this.cantidadCon = 0;
        
    }

   
    @Override
    public boolean agregar(Consulta con) {
        if (cantidadCon<consultas.length) {
            consultas[cantidadCon] = con;
            cantidadCon++;
            return true; 
        }
        return false; 
    }

    
    @Override
    public boolean modificar(String consultaId, Consulta nuevosDatos) {
        for (int i=0; i<cantidadCon; i++) {
            if (consultas[i].getIdConsulta().equals(consultaId)) {
                consultas[i] = nuevosDatos;
                return true;
            }
        }
        return false;
    }
    

    @Override
    public boolean eliminar(String idE) {
        for (int i=0; i<cantidadCon; i++) {
            if (consultas[i].getIdConsulta().equals(idE)) {
                for (int j=i; j<cantidadCon-1; j++) {
                    consultas[j] = consultas[j+1];
                }
                consultas[cantidadCon - 1] = null;
                cantidadCon--;
                return true;
            }
        }
        return false;
    }

    
    
    @Override
    public Consulta buscar(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Consulta[] ver() {
        Consulta[] listaReal = new Consulta[cantidadCon];
        for (int i = 0; i < cantidadCon; i++) {
            listaReal[i] = consultas[i];
        }
        return listaReal;
    }
    
    
    
    
    
    
    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Consulta[] getConsultas() {
        return consultas;
    }

    public void setConsultas(Consulta[] consultas) {
        this.consultas = consultas;
    } 
}
