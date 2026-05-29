package Main;

import java.util.Scanner;

public class main {

    static String[][] matriz = new String[3][3];
    static String[] jugador = new String[2];
    static Scanner teclado = new Scanner(System.in);
    static int turno = 1;

    public static void main(String[] args) {

        Menu();

    }

    public static void Menu() {

        boolean salir = false;
        do {
            System.out.println("\n/// Bienvenido al programa totito ///");
            System.out.println("1. Añadir Jugadores");
            System.out.println("2. Juega jugador 1 ");
            System.out.println("3. Juega jugador 2");
            System.out.println("4. Mostrar ganador ");
            System.out.println("5.Salir ");
            System.out.println("\n");

            System.out.print("Elija una opcion: ");
            int opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    uno(jugador);
                    break;

                case 2:
                    llenadodos(matriz);
                    tablon(matriz);
                    break;

                case 3:
                    llenadoUno(matriz);
                    tablon(matriz);
                    break;

                case 4:
                    tablon(matriz);
                    break;

                case 5:
                    System.out.println("Gracias por estar aqui en este programa :]");
                    salir = true;

                    break;

                default:
                    System.out.println("opcion no valida :[ ");
            }

        } while (!salir);
    }

    public static void uno(String[] vector) {

        System.out.println("Ingresar pocisiones de jugadores");
        for (int i = 0; i < jugador.length; i++) {
            System.out.print("Ingrese el usuario del jugador " + i + " = ");
            String names = teclado.next();
            jugador[i] = names;
        }

    }

    public static void tablon(String[][] matriz) {

        if (jugador[0] == null) {
            System.out.println("Es necesario quu llenes la opccion 1:p");

        } else {
            System.out.println("\n/ Juego /");
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[0].length; j++) {
                    System.out.print(matriz[i][j] + " ");
                }
                System.out.println(" ");
            }
        }
    }

    public static void llenadodos(String[][] matriz) {
        if (jugador[0] == null) {
            System.out.println("Es necesario quu llenes la opccion 1");
        } else {
            if (turno != 1) {
                System.out.println("\n Es turno del otro jugador :p");
                return;
            }
            System.out.print(" >. Ingrese indice de fila: ");
            int f = teclado.nextInt();
            System.out.print(" >. Ingrese indice de columna: ");
            int c = teclado.nextInt();
            System.out.print(" >. Ingrese la casilla O: ");
            String nuevo = teclado.next();

            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[0].length; j++) {
                    if (f == i && c == j) {
                        matriz[i][j] = "o";
                        turno = 2;
                    }
                }
            }
        }
    }

    public static void llenadoUno(String[][] matriz) {
        if (jugador[0] == null) {
            System.out.println("Es necesario quu llenes la opccion 1");
        } else {
            if (turno != 2) {
                System.out.println("\n Es turno del otro jugador :p");
                return;
            }
            System.out.print(" >. Ingrese indice de fila: ");
            int f = teclado.nextInt();
            System.out.print(" >. Ingrese indice de columna: ");
            int c = teclado.nextInt();
            System.out.print(" >. Ingrese la casilla X: ");
            String nuevo = teclado.next();

            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[0].length; j++) {
                    if (f == i && c == j) {
                        matriz[i][j] = "x";
                        turno = 1;
                    }
                }
            }

        }
    }

}
