import java.util.Arrays;
import java.util.Scanner;
/**
 * Ejercicio 03: Genera una aplicación que permite ingresar valores a un arreglo 
 * de cadenas. El arreglo almacena el número de elementos que el usuario lo 
 * disponga. Se puede plantear el escenario que se ingresan nombres de marcas de vehículos.
Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe permitir
* ingresar ese número de elementos.
Considere las siguientes excepciones, no se contabilizan dentro del número de 
elementos, marcas que comiencen con las letras A, C, T.
 * @author Leandro Naula, Jeremy Castillo
 * @version 1.0
 */
public class Ejercicio03_Vehiculos {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String marca;
        System.out.println("Dame tamanio: ");
        int tamanio = tcl.nextInt();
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