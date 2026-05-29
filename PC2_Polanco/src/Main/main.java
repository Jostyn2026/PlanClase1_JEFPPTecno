package Main;

import java.util.Scanner;

public class main {


    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        Scanner teclado = new Scanner(System.in);
        boolean salir = false;
        int opcion = 0;

        do {
            System.out.println("--- BIENVENIDO A ESTE MENU :) ---");
            System.out.println(">. Sumatoria de numeros ");
            System.out.println(">. Tablas de multiplicar ");
            System.out.println(">. Numeros Pares ");
            System.out.println(">. Cuenta Regresiva ");
            System.out.println(">. Sumando numeros enteros ");
            System.out.println(">. OFFline ");
            System.out.println(">. Solicitar numeros enteros ");
            System.out.println(">. NO. Digitos");
            System.out.println(">. OFFline ");
            System.out.println(">. Resta de numeros ");
            System.out.println(">. Salida, Grcias por estar :] ");

            System.out.print("Eliga una Opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    uno(teclado);
                    break;

                case 2:
                    dos(teclado);
                    break;

                case 3:
                    tres(teclado);
                    break;

                case 4:
                    cuatro(teclado);
                    break;

                case 5:
                    cinco(teclado);
                    break;

                case 6:
                    seis(teclado);
                    break;

                case 7:
                    siete(teclado);
                    break;

                case 8:
                    ocho(teclado);
                    break;

                case 9:
                    nueve(teclado);
                    break;

                case 10:
                    diez(teclado);
                    break;

                case 11:
                    System.out.println("Fin del programa, Gracias por probar :]");
                    salir = true;
                    break;

                default:
                    System.out.println("Opción no valida");
            }
        } while (!salir);
    }

    public static void uno(Scanner teclado) {
        System.out.print("Ingrese un numero para la sumatoria:");
        int num = teclado.nextInt();
        int suma = 0;

        System.out.print("El usuario ingresa " + num + ": el resultado es: ");

        for (int i = 1; i <= num; i++) {
            suma += i;
            if (i < num) {
                System.out.print(i + "+");
            } else {
                System.out.print(i);
            }
        }

        System.out.println(" = " + suma + ".");
    }

    public static void dos(Scanner teclado) {
        System.out.print("Ingrese el numero de la tabla ");
        int num = teclado.nextInt();

        for (int i = 1; i <= 15; i++) {
            System.out.println(num + " X " + i + " = " + (num * i));
        }
    }

    public static void tres(Scanner teclado) {
        System.out.print("Ingrese un numero, le mostraremos los numeros pares  ");
        int num = teclado.nextInt();

        System.out.println("El usuario ingresa " + num + ": el resultado es:");

        for (int i = 1; i <= num; i++) {
            if (i % 2 == 0) {
                if (i + 2 <= num) {
                    System.out.print(i + ",");
                } else {
                    System.out.print(i);
                }
            }
        }

        System.out.println();
    }

    public static void cuatro(Scanner teclado) {
        System.out.print("Ingrese un numero, le mostraremos la cuenta regresiva ");
        int num = teclado.nextInt();

        System.out.println("El usuario ingresa " + num + ": el resultado es:");

        for (int i = num; i >= 0; i--) {
            System.out.println(i);
        }
    }

    public static void cinco(Scanner teclado) {
        boolean salir = false;
        int num, suma = 0;
        String cadenaNumeros = "\n";

        while (!salir) {
            System.out.print("Ingrese un numero entero: ");
            num = teclado.nextInt();

            if (num != 0) {
                suma += num;
                cadenaNumeros += String.valueOf(num + "\n");
            } else {
                salir = true;
            }
        }
        
        System.out.println("Los numeros ingresados fueron: " + cadenaNumeros);
        System.out.print("La suma es: " + suma + "\n");
    }

    public static void seis(Scanner teclado) {
       System.out.println("MODO OFFline");
       System.out.println("no disponible");
    }

    public static void siete(Scanner teclado) {
        boolean salir = false;
        int numMayor = 0, num = 0;

        while (!salir) {
            System.out.print("Ingrese un numero entero: ");
            num = teclado.nextInt();

            if (num >= 0) {
                if (num > numMayor) {
                    numMayor = num;
                }
            } else {
                salir = true;
            }
        }
        
        System.out.println("El numero mayor es: " + numMayor + "\n");
    }

    public static void ocho(Scanner teclado) {
        int num = 0;
        
        System.out.print("Ingrese un numero: ");
        num = teclado.nextInt();
        
        System.out.println("El numero tiene " + String.valueOf(num).length() + " digitos.");
    }

    public static void nueve(Scanner teclado) {
        System.out.println("MODO OFFline");
        System.out.println("no disponible");
        
    }

    public static void diez(Scanner teclado) {
        System.out.print("Ingrese un numero para la resta:"); 
        int num = teclado.nextInt();
        int resta = 0;

        System.out.print("El usuario ingresa " + num + ": el resultado es: ");

        for (int i = num; i >= 1; i--) {
            resta -= i;
            if (i > 1) {
                System.out.print(i + "-");
            } else {
                System.out.print(i);
            }
        }

        System.out.println(" = " + resta + ".");
    }
}
