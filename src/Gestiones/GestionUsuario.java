/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import AtencionAmbulatoria.Usuario;
import Interfaces.Gestiones;


public class GestionUsuario implements Gestiones<Usuario>{
    private Usuario [] usuarios;
    private int cantidadUsu;

    public GestionUsuario() {
        this.usuarios = new Usuario[100];
        this.cantidadUsu = 0;
    }

    
    
    public Usuario[] getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(Usuario[] usuarios) {
        this.usuarios = usuarios;
    }

    public int getCantidadUsu() {
        return cantidadUsu;
    }

    public void setCantidadUsu(int cantidadUsu) {
        this.cantidadUsu = cantidadUsu;
    }

    public Usuario buscarPorDniEmpleado(String dniEmpleado) {
        for (int i = 0; i < cantidadUsu; i++) {
            if (usuarios[i].getEmpleado().getDni().equals(dniEmpleado)) {
            return usuarios[i];
            }
        }
        return null;
    }
    
    
    
    
    
    
    @Override
    public boolean agregar(Usuario u) {
        if(cantidadUsu<usuarios.length){
            usuarios[cantidadUsu] = u;
            cantidadUsu++;
            return true;
        }
        return false;
    }

    @Override
    public boolean modificar(String id, Usuario nuevosDatos) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean eliminar(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Usuario buscar(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Usuario[] ver() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   

   

   
}
