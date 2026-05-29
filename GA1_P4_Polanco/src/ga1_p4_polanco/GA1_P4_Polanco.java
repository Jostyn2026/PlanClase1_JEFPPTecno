
package ga1_p4_polanco;

import java.util.Scanner;


public class GA1_P4_Polanco {

  
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        
        System.out.println("* TIENDA DEL CHINNO * ");
        
        System.out.println("-La cantidad de toneladas se le seran mostradas en libras, arrobas u onzas");
        System.out.print("Ingrese la cantidad de toneladas del producto: ");
        double t = teclado.nextDouble();
        conversiones(t);
       
        
    }
    
    public static void conversiones(double t ){
        
        double libras = t * 2205;
        double onzas = t * 35270;
        double arroba = t *80;
        
        System.out.println("La cantidad de toneladas en libras del producto es de: " +libras);
        System.out.println("La cantidad de toneladas en onzas de producto es de: "+onzas);
        System.out.println("La cantidad de toneladas en arroba de producto es de: "+arroba);

        
    }
    
}
