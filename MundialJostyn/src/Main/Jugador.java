/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Computacion
 */
public class Jugador extends Persona {
     private int numCamisa;
    private int pocision;
    private int goles;
 
    
    public Jugador(){
        super();
        this. numCamisa = 0;
       this.pocision = 0;
        this.goles = 0;
    }
    
    public Jugador(String nombre, int edad , String nacionalidad, int altura ,int numCamisa, int pocision , int goles ){
        super(nombre, edad, nacionalidad, altura);
        this.numCamisa = numCamisa;
       this.pocision = pocision;
        this.goles = goles;

    }

    public void correr(){
        System.out.println("El jugador corre por la cancha ");   
    }
    
    public void patear(){
        System.out.println("El jugador patea la pelota ");   
    }
     
    public void anotargol(){
        System.out.println("El jugador anota el gol ");   
    }

    public int getNumCamisa() {
        return numCamisa;
    }

    public void setNumCamisa(int numCamisa) {
        this.numCamisa = numCamisa;
    }

    public int getPocision() {
        return pocision;
    }

    public void setPocision(int pocision) {
        this.pocision = pocision;
    }

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        this.goles = goles;
    }

    
  
    
    
    @Override
    public String toString(){
    return "\n Persona {\n"
            + "Nombre = " + super.getNombre()+"\n"
            + "Edad = " + super.getEdad()+"\n"
            + "Nacionalidad = " + super.getNacionalidad()+"\n"
            + "Nacionalidad = " + super.getAltura()+"\n"
            + "Numero de Camisa del jugador = " + numCamisa+"\n"
            + "Pocision = " + pocision +"\n"
            + "goles = " + goles +"\n"+ "}";
           
    }
}
