/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import AtencionAmbulatoria.Empleado;
import Interfaces.Gestiones;

public class GestionEmpleado implements Gestiones<Empleado>{
    private Empleado [] empleados;
    private int cantidadEm;

    public GestionEmpleado() {
        empleados = new Empleado[30];
        cantidadEm = 0;
    }

    
    @Override
    public boolean agregar(Empleado e) {
        if(cantidadEm<empleados.length){
            empleados[cantidadEm] = e;
            cantidadEm++;
            return true;
        }
        return false;
    }

    
    
    @Override
    public boolean modificar(String dniO, Empleado nuevosDatos) {
       for (int i=0; i<cantidadEm; i++) {
        if (empleados[i].getDni().equals(dniO)) {             
            empleados[i].setNombres(nuevosDatos.getNombres());
            empleados[i].setApellidos(nuevosDatos.getApellidos());
            empleados[i].setTelefono(nuevosDatos.getTelefono());
            empleados[i].setEmail(nuevosDatos.getEmail());            
            empleados[i].setDni(nuevosDatos.getDni());            
            return true;
        }
    }
    return false;
    }        
            
    @Override
    public boolean eliminar(String dni) {
        for (int i=0; i<cantidadEm; i++){
            if (empleados[i].getDni().equals(dni)){
                for (int j=i; j<cantidadEm-1; ++j){
                    empleados[j] = empleados[j+1];
                }
                empleados[cantidadEm-1] = null;
                cantidadEm--;               
                return true;
            }
        }            
        return false;       
    }

    
    
    
    
    @Override
    public Empleado buscar(String id) {
        for (int i = 0; i < cantidadEm; i++) {
            if (empleados[i].getDni().equals(id)) {
                return empleados[i];
            }
        }
        return null; 
    }

    @Override
    public Empleado[] ver() {
        Empleado[] listaReal = new Empleado[cantidadEm];
        for (int i = 0; i < cantidadEm; i++) {
            listaReal[i] = empleados[i];
        }
        return listaReal;
    }
    
    
    
    
    
    
    
    
    
    public Empleado[] getEmpleados() {
        return empleados;
    }

    public void setEmpleados(Empleado[] empleados) {
        this.empleados = empleados;
    }

    public int getCantidadEm() {
        return cantidadEm;
    }

    public void setCantidadEm(int cantidadEm) {
        this.cantidadEm = cantidadEm;
    }
    
    
    
    
    
    
    
}
