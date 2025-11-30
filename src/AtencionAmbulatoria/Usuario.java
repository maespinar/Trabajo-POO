/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AtencionAmbulatoria;

public class Usuario{
    private String username;
    private String passw;
    private String rol;
    private Empleado empleado;

    public Usuario(String username, String passw, String rol, Empleado empleado) {
        this.username = username;
        this.passw = passw;
        this.rol = rol;
        this.empleado = empleado;
    }

      
    
    
    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassw() {
        return passw;
    }

    public void setPassw(String passw) {
        this.passw = passw;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    
   

   
            
 
    
    
}
