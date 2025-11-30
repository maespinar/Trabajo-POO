/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Generaciones;

import AtencionAmbulatoria.Consultorio;
import AtencionAmbulatoria.Paciente;
import Empleados.Medico;

public class Cita {
    private String citaId;
    private String fecha;
    private String modalidad;
    private String estado;
    private Paciente paciente;
    private Medico medico;
    private Consultorio consultorio;
    private String signosVitales;
    private Consulta consulta;
    private boolean triajeCompletado;
    
    public Cita(String citaId, String fecha, String modalidad, Paciente paciente, Medico medico, Consultorio consultorio) {
        this.citaId = citaId;
        this.fecha = fecha;
        this.modalidad = modalidad;
        this.paciente = paciente;
        this.medico = medico;
        this.consultorio = consultorio;
        this.estado = "Programada";
        this.triajeCompletado = false;
    }

    public boolean isTriajeCompletado() { 
        return triajeCompletado; 
    }
    
    public void setTriajeCompletado(boolean triajeCompletado) { 
        this.triajeCompletado = triajeCompletado; 
    }
    
    public String getSignosVitales() { 
        return signosVitales; 
    }
    
    public void setSignosVitales(String s) { 
        this.signosVitales = s; 
    }

    public void confirmarCita(){
        this.estado = "Confirmada";
    }
    
    public void cancelar() {
        this.estado = "Cancelada";
    }
    
    public void marcarSala() {
        this.estado = "En Sala";
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }
    
    
    
    
    
    
    
    public String getCitaId() {
        return citaId;
    }

    public void setCitaId(String citaId) {
        this.citaId = citaId;
    }
    
    
  
    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Consultorio getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(Consultorio consultorio) {
        this.consultorio = consultorio;
    }
    
    
}
