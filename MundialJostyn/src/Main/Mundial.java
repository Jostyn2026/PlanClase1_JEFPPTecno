/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Computacion
 */
public class Mundial {
    private String campeon;
    private String pais;
    private int anio;
    private int cantEquipos;
    
    public Mundial(){
        this.campeon = "desconocido";
        this.pais = "desconocido";
        this.anio = 0;
        this.cantEquipos = 0;
    }
    
    public Mundial(String campeon, String pais, int anio, int cantEquipos ){
        this.campeon = campeon;
        this.pais = pais;
        this.anio = anio;
        this.cantEquipos = cantEquipos;
    }

    public void IniciarMundial(){
        System.out.println("El mundial a dado inicio");   
    }
    
    public void FinalizarMundial(){
        System.out.println("El mundial a finalizado");
    }

    public String getCampeon() {
        return campeon;
    }

    public void setCampeon(String campeon) {
        this.campeon = campeon;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getCantEquipos() {
        return cantEquipos;
    }

    public void setCantEquipos(int cantEquipos) {
        this.cantEquipos = cantEquipos;
    }
    
    @Override
    public String toString(){
    return "\n Mundial {\n"
            + "Cacmpeon = " + this.campeon+"\n"
            + "Pais = " + this.pais+"\n"
            + "Año = " + this.anio+"\n"
            + "CantEquipos = " + this.cantEquipos+"\n"+ "}";
    }
}
