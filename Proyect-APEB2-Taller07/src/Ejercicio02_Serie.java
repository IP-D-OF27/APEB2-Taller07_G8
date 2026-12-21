import java.util.Scanner;
/**
 * Ejercicio 02: Escriba un programa que permita presentar la siguiente serie:
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos 
 * @author Leandro Naula, Jeremy Castillo
 * @version 1.0
 */
public class Ejercicio02_Serie {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int a = 0, b = 1, fib = 1, numrs = 2;
        boolean esPrimo = false;
        System.out.println("Deme limite");
        int lim = tcl.nextInt();
        for (int i = 1; i <= lim; i++) {
            esPrimo = false;
            while (esPrimo == false) {
                esPrimo = true;
                for (int j = 2; j < numrs; j++) {
                    if (numrs % j == 0) {
                        esPrimo = false;
                        break;
                    }
                }
                if (esPrimo == false) {
                    numrs++;
                }
            }
            System.out.print(fib + "/" + numrs);
            if (i < lim) {
                System.out.print(", ");
            }
            fib = a + b;
            a = b;
            b = fib;
            numrs++;
        }
        System.out.println("");
    }
}
/***
 * EVIDENCIA DEL RUN:
Deme limite
9
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17, 21/19, 34/23
 * Pegue aquí la evidencia de la ejecución del .java
 */    
