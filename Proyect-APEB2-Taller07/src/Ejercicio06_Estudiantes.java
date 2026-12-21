import java.util.Scanner;
/**
 * Ejercicio 06: Analice el siguiente código Scanner entrada = new
 * Scanner(System.in); String[] estudiantes = {"Kimberly", "Hogan", "Teresa",
 * "Luis", "Mark", "Jennifer", "Alcides"}; String inicial; boolean bandera =
 * true; while(bandera){ System.out.println("Ingrese una letra"); inicial =
 * entrada.nextLine(); } Modifique el ciclo repetitivo para que salga del mismo,
 * cuando el usuario ingrese por teclado una letra que coincida con la primera
 * letra de los "nombres" contenidos en el arreglo estudiantes . Debe usar un
 * ciclo repetitivo para recorrer el arreglo estudiantes , y no quemar de forma
 * constante dichos iniciales, imagine que los estudiantes podrían contener
 * millones de nombres, por lo que fijar iniciales, es ineficiente.
 *
 * @author Jeremy Castillo, Leandro Naula
 * @version 1.0
 */
public class Ejercicio06_Estudiantes {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Scanner entrada = new Scanner(System.in);
        String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", "Jennifer", "Alcides"};
        String inicial;
        boolean bandera = true;
        while (bandera) {
            System.out.println("Ingrese una letra");
            inicial = entrada.nextLine();
            for (String estudiante : estudiantes) {
                if (inicial.charAt(0) == estudiante.charAt(0)) {
                    bandera = false;
                    System.out.println("La letra " + inicial + " coincide con la inicial de " + estudiante);
                }
            }
            if (bandera) {
                System.out.println("La letra " + inicial + " no coincide con ninguna inicial. Intente de nuevo.");
            }
        }
        System.out.println("Fin del programa");
    }
}
/**
 * *
 * EVIDENCIA DEL RUN: compile-single: run-single: 
 *Ingrese una letra
N
La letra N no coincide con ninguna inicial. Intente de nuevo.
Ingrese una letra
O
La letra O no coincide con ninguna inicial. Intente de nuevo.
Ingrese una letra
A
La letra A coincide con la inicial de Alcides
Fin del programa
BUILD SUCCESSFUL (total time: 5 seconds)

 */
