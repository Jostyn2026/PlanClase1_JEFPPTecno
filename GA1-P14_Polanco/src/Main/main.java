
package Main;

import java.util.Scanner;


public class main {


    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("-AKINATOR-");
        
        System.out.print("Ingresa tu edad, adivinaremos tu fecha de nacimiento: ");
        int e = teclado.nextInt();
        fecha(e);
    }
    
    
    public static void fecha(int e){
        
        int edad = 2026 - e;
        
        System.out.println("Tu ano de nacimeinto es " + edad + " Lo adivine, cierto?");
        
    }
    
}
