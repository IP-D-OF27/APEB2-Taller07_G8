import java.util.Scanner;
/**
 * Ejercicio 01: Con el objetivo de practicar el uso del ciclo repetitivo para,
 * se propone que dado un límite, se presentan las siguientes figuras.
 * Por ejemplo, si el límite es 4 :
 * @author Jeremy Castillo, Leandro Naula
 * @version 1.0
 */
public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        int lim;
        Scanner tcl = new Scanner(System.in);
        System.out.println("Deme Limite: ");
        lim = tcl.nextInt();
        //Figura 1
        System.out.println("FIGURA 1");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        //Figura 2
        System.out.println("FIGURA 2");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim - i + 1; j++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= 2 * i - 1; c++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        //Figura 3
        System.out.println("FIGURA 3");
        //Parte superior
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim - i + 1; j++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= 2 * i - 1; c++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        //Parte inferior
        for (int i = lim - 1; i >= 1; i--) {
            for (int j = 1; j <= lim - i + 1; j++) {
                System.out.print(" ");
            }
            for (int c = 1; c <= 2 * i - 1; c++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }   
    //AQUÍ AGREGUE TODO SU CÓDIGO...
}
/***
 * EVIDENCIA DEL RUN:
Deme Limite: 
5
FIGURA 1
*
**
***
****
*****
FIGURA 2
     *
    ***
   *****
  *******
 *********
FIGURA 3
     *
    ***
   *****
  *******
 *********
  *******
   *****
    ***
     *
 * Pegue aquí la evidencia de la ejecución del .java
 */