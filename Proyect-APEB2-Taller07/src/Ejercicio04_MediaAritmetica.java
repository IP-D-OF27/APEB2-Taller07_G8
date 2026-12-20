/**
 * Ejercicio 04: "Texto del enunciado del ejercicio/problema...."
 * @author NombreAutor
 * @version 1.0
 */
public class Ejercicio04_MediaAritmetica {
    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int sumatoria = 0, arriba = 0, abajo = 0;
        double promedio;
        for (int num : arreglo) {
            sumatoria += num;
        }
        promedio = sumatoria / arreglo.length;
        for (int num : arreglo) {
            if(num > promedio)
                arriba ++;
            else
                abajo ++;
        }
        System.out.println("Arriba de "+ promedio +"hay: " + arriba);
        System.out.println("Debajo de " + promedio +"hay: " + abajo);
    }
    //AQUÍ AGREGUE TODO SU CÓDIGO...
}
/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */