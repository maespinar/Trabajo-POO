/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Generaciones;

import Interfaces.Gestiones;


public class Receta implements Gestiones<Medicamento> {
    private Medicamento[]medicamentos;
    private int cantidadMed;

    public Receta() {
        this.medicamentos = new Medicamento[10];
        this.cantidadMed=0;
        
    }

    
    @Override
    public boolean agregar(Medicamento medi) {
        if (cantidadMed<medicamentos.length ) {
            medicamentos[cantidadMed] = medi;
            cantidadMed++;
            return true;
        }
        return false; 
    }

    @Override
    public boolean modificar(String nombre, Medicamento nuevosDatos) {
        for (int i=0; i<cantidadMed; i++) {
            if (medicamentos[i].getNombre().equals(nombre)) {
                medicamentos[i].setDosis(nuevosDatos.getDosis());
                medicamentos[i].setDuracion(nuevosDatos.getDuracion());
                medicamentos[i].setFrecuencia(nuevosDatos.getFrecuencia());
                medicamentos[i].setMarca(nuevosDatos.getMarca());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(String medicamentoE) {
        for (int i=0; i<cantidadMed; i++) {
            if (medicamentos[i].getNombre().equals(medicamentoE)) {               
                for (int j=i; j<cantidadMed-1; j++) {
                    medicamentos[j] = medicamentos[j+1];
                }
                medicamentos[cantidadMed-1] = null;
                cantidadMed--;
                return true;
            }
        }
        return false;
    }

    
    @Override
    public Medicamento buscar(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Medicamento[] ver() {
        Medicamento[] listaReal = new Medicamento[cantidadMed];
        for (int i = 0; i < cantidadMed; i++) {
            listaReal[i] = medicamentos[i];
        }
        return listaReal;      
    }
    
    
    

    

    
    
    
    
 
    
    
}
