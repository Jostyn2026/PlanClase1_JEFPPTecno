
package Main;

import java.util.Scanner;


public class main {

   
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("* Comparacion de numeros *");
        
        System.out.print("Ingrese el primer numero: ");
        int num1 = teclado.nextInt();
        
        System.out.print("Ingrese el segundo numero: ");
        int num2 = teclado.nextInt();
        
        primero(num1,num2);
        destruccion(num1,num2);
        
        System.out.print("Ingrese el tercer numero numero: ");
        int num3 = teclado.nextInt();
        
        System.out.print("Ingrese el cuarto numero: ");
        int num4 = teclado.nextInt();
        
        segundo(num3,num4);
        
    }
    
    public static void primero(int num1, int num2){
        
        if (num1 > num2 ){
            
            System.out.println("tu primer numero si es mayor al segundo");
            System.out.println("Evaluaremos tus siguientes numeros");
        }else{}
    }
    
    public static void segundo(int num3, int num4){
        
        if (num3 < num4 ){
            
            System.out.println("Has tenido exito tu tercer numero es menor al cuarto numero :]");
        }else{ 
            System.out.println("OH no te ha faltado logica");   
        }
        
        
    }
    
     public static void destruccion(int num1, int num2){
        
        if (num1 < num2 ){
            
            System.out.println("HAS DESTRUIDO EL PROGRAMA XD XD");
        }else{}
    }
    
    
}
