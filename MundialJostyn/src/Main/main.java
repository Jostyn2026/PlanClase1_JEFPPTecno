/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import java.util.Scanner;

/**
 *
 * @author Computacion
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner teclado = new Scanner(System.in);
        boolean salir = false;
        int opcion = 0;

        do {
            System.out.println("--- BIENVENIDO AL MENU MUNDIAL :) ---");
            System.out.println(">.1 Crear Mundial ");
            System.out.println(">.2 Crear Jugador ");
            System.out.println(">.3 Crear Seleccion ");
            System.out.println(">.4 Ver Jugador  ");
            System.out.println(">.5 Ver mundial ");
            System.out.println(">.6 Incognita ");
            System.out.println(">.7 salir  ");
           

            System.out.print("Eliga una Opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                 
                    System.out.print("Ingrese el pais: ");
                    String pais = teclado.next();
                    System.out.print("Ingrese el año: ");
                    int anio = teclado.nextInt();
                    System.out.print("Ingrese la cantidad de equipos: ");
                    int cantEquipos = teclado.nextInt();
                    
                    Mundial mundial1 = new Mundial("Desconocido",pais , anio , cantEquipos );
                    System.out.println(mundial1);

                    break;

                case 2:
                    System.out.print("Ingrese el nombre del jugador: ");
                    String nombre = teclado.next();
                    System.out.print("Ingrese la edad del jugador: ");
                    int edad = teclado.nextInt();
                    System.out.print("Ingrese la nacionalidad del jugador: ");
                    String nacionalidad = teclado.next();
                    System.out.print("Ingrese la altura del jugador: ");
                    int altura = teclado.nextInt();
                    
                    
                    Jugador jugador1 = new Jugador(nombre,edad,nacionalidad,altura, 0 , 0 , 0);
                    System.out.println(jugador1);
                  
                    break;

                case 3:
                    
            
                    break;

                case 4:
                  
                    break;

                case 5:

                    break;

                case 6:
                
                    break;

                case 7:
                     System.out.println("Fin del programa, Gracias por probar :]");
                    salir = true;
                    break;

                default:
                    System.out.println("Opción no valida");
            }
        } while (!salir);
    }
    }
    

