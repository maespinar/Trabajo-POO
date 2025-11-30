/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Generaciones;




public class Factura{ 
    private String numeroFactura;
    private String fechaEmision;
    private String metodoPago; 
    private double total;
    private String descripcion;

    public Factura(String numeroFactura, String fechaEmision, String metodoPago, double total, String descripcion) {
        this.numeroFactura = numeroFactura;
        this.fechaEmision = fechaEmision;
        this.metodoPago = metodoPago;
        this.total = total;
        this.descripcion = descripcion;
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
 
    
    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    

    public void VerInfo() {
       
    }
}