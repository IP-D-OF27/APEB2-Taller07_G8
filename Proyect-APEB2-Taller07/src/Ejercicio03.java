import java.util.Arrays;
import java.util.Scanner;
/**
 * Ejercicio 0X: "Texto del enunciado del ejercicio/problema...."
 * @author NombreAutor
 * @version 1.0
 */
public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tamanio = 0;
        String marca;
        System.out.println("Dame tamanio: ");
        tamanio = tcl.nextInt();
        String marcas[] = new String[tamanio];
        for (int i = 0; i < marcas.length; i++) {
            while(true){
                System.out.println("Deme marca:");
                marca = tcl.next();
                char inicia = marca.charAt(0);
                if(inicia != 'A' && inicia != 'C' && inicia != 'T')
                    break;
                else 
                    System.out.println("Error marca");
            }  
            marcas[i] = marca;
        }
        System.out.println("MARCAS VALIDAD: " + Arrays.deepToString(marcas));
    }
    //AQUÍ AGREGUE TODO SU CÓDIGO...
}
/***
 * EVIDENCIA DEL RUN:
Dame tamanio: 
3
Deme marca:
Toyota
Error marca
Deme marca:
Jeep
Deme marca:
Hyundai
Deme marca:
Mercedes
MARCAS VALIDAD: [Jeep, Hyundai, Mercedes]
 * Pegue aquí la evidencia de la ejecución del .java
 */