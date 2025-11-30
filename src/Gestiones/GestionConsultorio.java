/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import AtencionAmbulatoria.Consultorio;
import Interfaces.Gestiones;


public class GestionConsultorio implements Gestiones<Consultorio>{
    private Consultorio [] consultorios;
    private int cantidadCon;

    public GestionConsultorio() {
        consultorios = new Consultorio[30];
        cantidadCon = 0;
    }

    
    @Override
    public boolean agregar(Consultorio c) {
        if(cantidadCon<consultorios.length){
            consultorios[cantidadCon] = c;
            cantidadCon++;
            return true;
        }
        return false;  
    }

    
    @Override
    public boolean modificar(String codigoO, Consultorio nuevosDatos) {
        for (int i = 0; i < cantidadCon; i++) {
            if (consultorios[i].getCodigo().equals(codigoO)) {
                consultorios[i] = nuevosDatos;      
                return true; 
            }
        }
        return false;   
    }

    
    @Override
    public boolean eliminar(String codigo) {
        for (int i=0; i<cantidadCon; i++){
            if (consultorios[i].getCodigo().equals(codigo)){
                for (int j=i; j<cantidadCon-1; ++j){
                    consultorios[j] = consultorios[j+1];
                }
                consultorios[cantidadCon-1] = null;
                cantidadCon--;
                
                return true;
            }
        }            
        return false;
    }

    
    
    @Override
    public Consultorio buscar(String id) {
        for (int i = 0; i < cantidadCon; i++) {
            if (consultorios[i].getCodigo().equals(id)) {
                return consultorios[i];
            }
        }
        return null;
    }

    @Override
    public Consultorio[] ver() {
        AtencionAmbulatoria.Consultorio[] listaReal = new AtencionAmbulatoria.Consultorio[cantidadCon];
        System.arraycopy(consultorios, 0, listaReal, 0, cantidadCon);
        return listaReal;
    }
    
    
    
}
