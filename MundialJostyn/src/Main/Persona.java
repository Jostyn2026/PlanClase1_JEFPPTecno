/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Computacion
 */
public class Persona {
    private String nombre;
    private int edad;
    private String nacionalidad;
    private float altura;
    
    public Persona(){
        this.nombre = "desconocido";
       this.edad = 0;
        this.nacionalidad = "desconocido";
        this.altura = 0;
    }
    
    public Persona(String nombre, int edad , String nacionalidad, int altura ){
        this.nombre = nombre;
       this.edad = edad;
        this.nacionalidad = nacionalidad;
        this.altura = altura;
    }

    public void respirar(){
        System.out.println("La persona respira");   
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }
    
  
    
    
    @Override
    public String toString(){
    return "\n Persona {\n"
            + "nombre = " + this.nombre+"\n"
            + "edad = " + this.edad+"\n"
            + "nacionalidad = " + this.nacionalidad+"\n"
            + "altura = " + this.altura+"\n"+ "}";
    }
}


