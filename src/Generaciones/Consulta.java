/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Generaciones;

public class Consulta {
    private String idConsulta;
    private String motivoC;
    private String diagnostico;
    private String plan;
    private Receta receta;
    private String estado;
    private double costo;
    private Cita cita;
    private String signosVitales;
    private Orden[] ordenes; 
    private int numOrdenes;

    public Consulta(String idConsulta, String motivoC, String diagnostico, String plan, String estado, double costo) {
        this.idConsulta = idConsulta;
        this.motivoC = motivoC;
        this.diagnostico = diagnostico;
        this.plan = plan;
        this.estado = estado;
        this.costo = costo;
        this.ordenes = new Orden[5]; 
        this.numOrdenes = 0;
        this.receta=new Receta();
    }

    
    public String getSignosVitales() {
        return signosVitales;
    }

    public void setSignosVitales(String signosVitales) {
        this.signosVitales = signosVitales;
    }

    
    
    
    public void abrirConsulta(){
        this.estado = "Abierta";
    }
    
    public void cerrarConsulta(){
        this.estado = "Cerrado";
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public void agregarOrden(Orden orden) {
        if (numOrdenes < ordenes.length) {
            ordenes[numOrdenes] = orden;
            numOrdenes++;
        }
    }

    

    
    public double calcularTotalConsulta() {
        double total = 80.0; // Precio base de la consulta médica
        
        for (int i = 0; i < numOrdenes; i++) {
            if (ordenes[i] != null) {
                total += ordenes[i].getCosto();
            }
        }
        return total;
    }

    
    
    
    
    
    
    public Cita getCita() {
        return cita;
    }

    public void setCita(Cita cita) {
        this.cita = cita;
    }

    
    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

   
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    
    public String getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(String idConsulta) {
        this.idConsulta = idConsulta;
    }

    public String getMotivoC() {
        return motivoC;
    }

    public void setMotivoC(String motivoC) {
        this.motivoC = motivoC;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public Receta getReceta() {
        return receta;
    }

    public void setReceta(Receta receta) {
        this.receta = receta;
    }
    
    
    public Orden[] getOrdenes() { 
        return ordenes; 
    }
    public int getNumOrdenes() { 
        return numOrdenes; 
    }

    public void setOrdenes(Orden[] ordenes) {
        this.ordenes = ordenes;
    }

    public void setNumOrdenes(int numOrdenes) {
        this.numOrdenes = numOrdenes;
    }
    
    
}
    

