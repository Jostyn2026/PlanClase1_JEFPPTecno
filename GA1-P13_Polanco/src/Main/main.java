
package Main;

import java.util.Scanner;


public class main {

  
    public static void main(String[] args) {
       Scanner teclado = new Scanner (System.in);
       
        System.out.println("-PROGRAMA DE NOTAS");
        System.out.print("Ingrese su nota del parcial: ");
        int n = teclado.nextInt();
        nota(n);
    }
    
    
    public static void nota( int n){
        
          if (n > 61 ){
            
            System.out.println("Felicidades has ganado tu parceal :]");
            
        }else{
              
              System.out.println("Tu nota es baja, tendras que ir a retrancas");
        }
   
        
    }
    
    
}
