/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import Generaciones.Factura;
import Interfaces.Gestiones;

public class GestionFactura implements Gestiones<Factura>{
    private Factura [] facturas;
    private int cantidadFac;

    public GestionFactura(){
        facturas = new Factura[30];
        cantidadFac = 0;
    }

    @Override
    public boolean agregar(Factura f) {
        if (cantidadFac < facturas.length) {
            facturas[cantidadFac] = f;
            cantidadFac++;
            return true;
        }
        return false;
    }

    @Override
    public boolean modificar(String id, Factura nuevosDatos) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean eliminar(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Factura buscar(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Factura[] ver() {
        Factura[] listaReal = new Factura[cantidadFac];
        System.arraycopy(facturas, 0, listaReal, 0, cantidadFac);
        return listaReal;
    }

    
    
    
    
    
    
    
    
    
    public Factura[] getFacturas() {
        return facturas;
    }

    public void setFacturas(Factura[] facturas) {
        this.facturas = facturas;
    }

    public int getCantidadFac() {
        return cantidadFac;
    }

    public void setCantidadFac(int cantidadFac) {
        this.cantidadFac = cantidadFac;
    }
    
   
    
    
    
    
    
    
    
    
}