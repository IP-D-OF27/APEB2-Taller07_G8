/**
 * Ejercicio 04: Dado el arreglo; determinar cuantos elementos están arriba de
 * la media aritmética y cuantos están por debajo de la media aritmética.
int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
 * @author Jeremy Castillo, Leandro Naula
 * @version 1.0
 */
public class Ejercicio04_MediaAritmetica {
    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int suma = 0, arriba = 0, abajo = 0, iguales = 0;
        double media;
        for (int i = 0; i < arreglo.length; i++) {
            suma = suma + arreglo[i];
        }
        media = (double) suma / arreglo.length;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media) {
                arriba++;
            } else if (arreglo[i] < media) {
                abajo++;
            } else {
                iguales++;
            }
        }
        System.out.printf("Media aritmetica: %.2f%n", media);
        System.out.println("Elementos arriba de la media: " + arriba);
        System.out.println("Elementos abajo de la media: " + abajo);
        System.out.println("Elementos iguales a la media: " + iguales);
    }
}
/***
 * EVIDENCIA DEL RUN:
Media aritmetica: 9,54
Elementos arriba de la media: 8
Elementos abajo de la media: 5
Elementos iguales a la media: 0
 * Pegue aquí la evidencia de la ejecución del .java
 */