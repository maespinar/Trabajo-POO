/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

public interface Gestiones<T> {
    
    public boolean agregar(T objeto);
    public boolean modificar(String id, T nuevosDatos);
    public boolean eliminar(String id);
    public T buscar(String id);
    public T[] ver();
    
}
