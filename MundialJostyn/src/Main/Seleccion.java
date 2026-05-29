/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Computacion
 */
public class Seleccion extends Pais {
    private String nombreSeleccion;
    private String grupo;
    private int puntos;
    private String escudo;
    
    public Seleccion(){
        super();
        this.nombreSeleccion = "desconocido";
        this.grupo = "desconocido";
        this.puntos = 0;
        this.escudo = "desconocido";
    }
    
    public Seleccion (String nombreSeleccion, String grupo, int puntos, String escudo ){
       this.nombreSeleccion = nombreSeleccion;
        this.grupo = grupo;
        this.puntos = puntos;
        this.escudo = escudo;
    }

    public void agregarJugador(){
     
        System.out.println("El jugador a sido agregado con exito ");
        
    }

    public String getNombreSeleccion() {
        return nombreSeleccion;
    }

    public void setNombreSeleccion(String nombreSeleccion) {
        this.nombreSeleccion = nombreSeleccion;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public String getEscudo() {
        return escudo;
    }

    public void setEscudo(String escudo) {
        this.escudo = escudo;
    }

    @Override
    public String toString(){
    return "\n Seleccion  {\n"
            + "Cacmpeon = " + this.campeon+"\n"
            + "Pais = " + this.pais+"\n"
            + "Año = " + this.anio+"\n"
            + "CantEquipos = " + this.cantEquipos+"\n"+ "}";
    }
}
