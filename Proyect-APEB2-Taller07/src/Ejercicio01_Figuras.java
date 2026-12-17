import java.util.Scanner;
/**
 * Ejercicio 01: Con el objetivo de practicar el uso del ciclo repetitivo para 
 * , se propone que dado un límite, se presentan las siguientes figuras.
 * Por ejemplo, si el límite es 4 :
 * @author NombreAutor
 * @version 1.0
 */

public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        //Figura 1
        int lim;
        Scanner tcl = new Scanner(System.in);
        System.out.println("Deme Limite: ");
        lim = tcl.nextInt();
        System.out.println("FIGURA 1");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    //Figura 2
    
    
    
    
    
    
    //AQUÍ AGREGUE TODO SU CÓDIGO...
}

/***
 * EVIDENCIA DEL RUN:
Deme Limite: 
6
FIGURA 1
*
**
***
****
*****
******
 * Pegue aquí la evidencia de la ejecución del .java
 */