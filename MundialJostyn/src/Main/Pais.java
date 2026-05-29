/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Computacion
 */
public class Pais {

    private String nombre;
    private String bandera;
    private String himno;
    private String capital;
    private String idioma;
    
    public Pais(){
        this.nombre = "desconocido";
        this.bandera = "desconocido";
        this.himno = "desconocido";
        this.capital = "desconocido";
        this.idioma = "/*desconocido*/";
        
    }
    
    public Pais(String nombre,String bandera, String himno,String capital,String idioma ){
        this.nombre = nombre;
        this.bandera = bandera;
        this.himno = himno;
        this.capital = capital;
        this.idioma = idioma;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getBandera() {
        return bandera;
    }

    public void setBandera(String bandera) {
        this.bandera = bandera;
    }

    public String getHimno() {
        return himno;
    }

    public void setHimno(String himno) {
        this.himno = himno;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

  
    
}
