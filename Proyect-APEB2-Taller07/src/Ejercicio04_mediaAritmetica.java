import java.util.Scanner;
/**
 * Ejercicio 0X: "Texto del enunciado del ejercicio/problema...."
 * @author NombreAutor
 * @version 1.0
 */

public class Ejercicio04_mediaAritmetica {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int sumatoria = 0, arriba = 0, abajo = 0;
        double promedio = 0;
        for (int num: arreglo) {
            sumatoria += num;
        }
        promedio = sumatoria / arreglo.length;
       
        
        
        
    }
    
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */