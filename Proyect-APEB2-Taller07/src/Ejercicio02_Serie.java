import java.util.Scanner;
/**
 * Ejercicio 02: "Texto del enunciado del ejercicio/problema...."
 * @author Leandro, Jeremy
 * @version 1.0
 */

public class Ejercicio02_Serie {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int a = 0, b = 1, fib = 1, numrs = 2, contP = 0;
        boolean esPrimo = false;
        System.out.println("Deme limite"); 
        int lim = tcl.nextInt();
        for (int i = 1; i <= lim; i++) {
            System.out.print(fib + ",");
            fib = a + b;
            a = b;
            b = fib;
        }
        System.out.println("");
        while (contP <= lim) {   
            for (int i = 2; i <= numrs; i++) {
                if(numrs % i == 0){
                   esPrimo = false;
                   break; 
                }  
            }
           if(esPrimo == true){
                    System.out.println(numrs);
                    contP++;
                }  
            numrs++;
            esPrimo = true;
            
            
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
   
    
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */