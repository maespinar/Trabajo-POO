/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestiones;

import AtencionAmbulatoria.Consultorio;
import AtencionAmbulatoria.Empleado;
import AtencionAmbulatoria.Paciente;
import AtencionAmbulatoria.Usuario;
import Empleados.Administrador;
import Empleados.Cajero;
import Empleados.Enfermero;
import Empleados.Medico;
import Empleados.Recepcionista;
import Generaciones.Cita;

public class SistemaGestion {
    private GestionPaciente gestionPacientes;
    private GestionEmpleado gestionEmpleados;
    private GestionConsultorio gestionConsultorios;
    private GestionConsulta gestionConsultas;
    private GestionCita gestionCitas;
    private GestionFactura gestionFacturas;
    private GestionUsuario gestionUsuarios;
    
    
    

    public SistemaGestion() {
        this.gestionPacientes = new GestionPaciente();
        this.gestionEmpleados = new GestionEmpleado();
        this.gestionConsultorios = new GestionConsultorio();
        this.gestionConsultas = new GestionConsulta();
        this.gestionCitas = new GestionCita();
        this.gestionFacturas = new GestionFactura();
        this.gestionUsuarios = new GestionUsuario();
        
        Administrador.gestionEmpleado = this.gestionEmpleados;
        Administrador.gestionConsultorio = this.gestionConsultorios;
        Administrador.gestionConsulta = this.gestionConsultas;
        Recepcionista.gestionPaciente = this.gestionPacientes;
        Recepcionista.gestionCita = this.gestionCitas;
        Recepcionista.gestionEmpleado = this.gestionEmpleados; 
        Recepcionista.gestionConsultorio = this.gestionConsultorios; 
        Medico.gestionConsulta = this.gestionConsultas;
        Cajero.gestionFactura = this.gestionFacturas;
        Cajero.gestionConsulta = this.gestionConsultas;        
        Enfermero.gestionCitas = this.gestionCitas;
        Enfermero.gestionConsultas = this.gestionConsultas;
        this.cargar();
               
    }

    
    public Usuario login(String userIngresado, String passIngresada) {
        int total = this.gestionUsuarios.getCantidadUsu();     
        Usuario[] lista = this.gestionUsuarios.getUsuarios(); 
        
        for (int i = 0; i < total; i++) {            
            if (lista[i].getUsername().equals(userIngresado) && lista[i].getPassw().equals(passIngresada)) {
                return lista[i]; 
            }
        }       
        return null;
    }
    
    
    
    public boolean registrarNuevoUsuario(String user, String pass, String rol, Empleado em){
        Usuario u = new Usuario(user,pass,rol,em);
        return this.gestionUsuarios.agregar(u);
    }

    
    
    private void cargar(){
        Medico drHouse = new Medico("Diagnostico", "house@mail.com", "11111111", "Gregory", "House", "555-1234");  
        this.gestionEmpleados.agregar(drHouse);
        registrarNuevoUsuario("housito", "house", "Medico", drHouse);
      
        Administrador admin = new Administrador("diegonator", "74819553", "Diego", "Medina", "99699");
        this.gestionEmpleados.agregar(admin);
        this.registrarNuevoUsuario("diego", "123", "Administrador", admin);
      
        Recepcionista recep = new Recepcionista("Recemail", "6996", "Fer", "toto", "21939823");
        this.gestionEmpleados.agregar(recep);
        this.registrarNuevoUsuario("fer", "123", "Recepcionista", recep);

        Enfermero enfermero = new Enfermero("enfermeromail", "789456", "matias", "espinar", "123456");
        this.gestionEmpleados.agregar(enfermero);
        this.registrarNuevoUsuario("enf", "123", "Enfermero", enfermero);
        
        Cajero cajero = new Cajero("carlosds123", "3848199", "carlos","contreras","123123");
        this.gestionEmpleados.agregar(cajero);
        this.registrarNuevoUsuario("carlos", "car", "Cajero", cajero);
      
    
    }
    
    

 
    
   
    
    public GestionPaciente getGestionPacientes() {
        return gestionPacientes;
    }

    public void setGestionPacientes(GestionPaciente gestionPacientes) {
        this.gestionPacientes = gestionPacientes;
    }

    public GestionEmpleado getGestionEmpleados() {
        return gestionEmpleados;
    }

    public void setGestionEmpleados(GestionEmpleado gestionEmpleados) {
        this.gestionEmpleados = gestionEmpleados;
    }

    public GestionConsultorio getGestionConsultorios() {
        return gestionConsultorios;
    }

    public void setGestionConsultorios(GestionConsultorio gestionConsultorios) {
        this.gestionConsultorios = gestionConsultorios;
    }

    public GestionConsulta getGestionConsultas() {
        return gestionConsultas;
    }

    public void setGestionConsultas(GestionConsulta gestionConsultas) {
        this.gestionConsultas = gestionConsultas;
    }

    public GestionCita getGestionCitas() {
        return gestionCitas;
    }

    public void setGestionCitas(GestionCita gestionCitas) {
        this.gestionCitas = gestionCitas;
    }

    public GestionFactura getGestionFacturas() {
        return gestionFacturas;
    }

    public void setGestionFacturas(GestionFactura gestionFacturas) {
        this.gestionFacturas = gestionFacturas;
    }

    public GestionUsuario getGestionUsuarios() {
        return gestionUsuarios;
    }

    public void setGestionUsuarios(GestionUsuario gestionUsuarios) {
        this.gestionUsuarios = gestionUsuarios;
    }
    
    
    
    
    
 
}
