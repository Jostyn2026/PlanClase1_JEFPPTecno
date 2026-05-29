package Main;

import java.util.Scanner;

public class main {

    static Scanner teclado = new Scanner(System.in);
    static String[][] matriz1 = new String[25][25];
    static String[][] matriz2 = new String[15][15];
    static String[] vector1 = new String[50];
    static String[] vector2 = new String[10];
    static int asientos;
    static int edad;
    static int pago;

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        boolean salir = false;

        do {
            System.out.println("*// Bienvenido a cine Cinepolis* //*");
            System.out.println("\n");
            System.out.println("- le ofrecemos: ");
            System.out.println("1. Compra de Tickets ");
            System.out.println("2. Ver Salas ");
            System.out.println("3. Ver clientes ");
            System.out.println("4. Dulceria ");
            System.out.println("5. Ganancias ");
            System.out.println("6. Salir ");

            System.out.print(">. Ingrese la opcion que desea elejir: ");
            int opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    compra(vector1);
                    break;

                case 2:
                    salaCine(matriz1);
                    sala1(matriz1);
                    salaCine2(matriz2);
                    sala2(matriz2);
                    break;

                case 3:
                    break;

                case 4:
                    break;

                case 5:
                    break;

                case 6:
                    System.out.println("Esperamos que alla tenido una buena atencion :)");
                    salir = true;
                    break;

                default:
                    System.out.println("Ninguna de las opciones que elijio son validas :p");
                    break;

            }

        } while (!salir);

    }

    public static void compra(String vector[]) {
        System.out.print("\n>.Ingrese su nombre por favor: ");
        String nombre = teclado.next();
        System.out.println("\n- si usted es mayor de edad, se le aplicara un descuento del 30% por nuestra promocion del mes de marzo :]");
        System.out.print(">.Ingrese su edad plis: ");
        edad = teclado.nextInt();

        System.out.println("\n- A continuacion le mostraremos la cartelera de Cinepolis:");
        System.out.println("1. Scream VII ");
        System.out.println("2. Toy Story 5 ");
        System.out.print(">. Elije la pelicula que deseara ver: ");
        int op = teclado.nextInt();

        switch (op) {
            case 1:

                salaCine(matriz1);
                sala1(matriz1);
                llenadosalas(matriz1);
                sala1(matriz1);
                pago();
                break;
            case 2:

                salaCine2(matriz2);
                sala2(matriz2);
                llenadosalas(matriz2);
                sala2(matriz2);
                pago();
               break;

        }

    }

    public static void salaCine(String[][] matriz) {
        System.out.println("\n /*/ SALA CINEPOLIS /*/ ");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                matriz[i][j] = " o ";
            }
        }
    }

    public static void salaCine2(String[][] matriz) {
        System.out.println("\n /*/ SALA CINEPOLIS /*/ ");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                matriz[i][j] = " o ";
            }
        }
    }

    public static void sala1(String[][] matriz) {
        System.out.println("\n/ Sala Cinepolis 1/");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(" ");
        }
    }

    public static void sala2(String[][] matriz) {
        System.out.println("\n/ Sala Cinepolis 2/");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println("o");
        }
    }

    public static void llenadosalas(String[][] matriz) {
        System.out.println("\n>. Ingrese la cantidad de asientos que desea comprar: ");
        asientos = teclado.nextInt();
        if (asientos > 10) {
            System.out.println("-Lo sentimos nuestros cupos estan limitados :[\n");
        } else {
            System.out.println("\n /*/ Elije tu lugar con nosotros :) ");

            System.out.print(" >. Ingrese indice de fila: ");
            int f = teclado.nextInt();
            System.out.print(" >. Ingrese indice de columna: ");
            int c = teclado.nextInt();
            System.out.print(" >. Ingrese su posicion x: ");
            String nuevo = teclado.next();
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[0].length; j++) {
                    if (f == i && c == j) {
                        matriz[i][j] = "X";
                    }
                }
            }

        }
    }

    public static void pago() {

        if (edad > 50) {

            System.out.println("\nPor ser mayor de edad cuentas con promocion mes de marzo" + pago * 0.03);
        } else {
            int pagoJ = 120 * asientos;
            System.out.println("\nSu costo total es de " + pagoJ + "por total de tus voletos :p");
        }

    }
}
