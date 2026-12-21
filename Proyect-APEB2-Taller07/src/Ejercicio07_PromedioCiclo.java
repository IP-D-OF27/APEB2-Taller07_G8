import java.util.Random;
/**
 * Ejercicio 07: El primer ciclo paralelo C, cuenta con 24 estudiantes, de los
 * cuales al finalizar el ciclo, la Dirección de la carrera de Computación a
 * solicitó las siguientes estadísticas en función a los promedios obtenidos del
 * ciclo por estudiantes (use 1 arreglo, no matrices, y para el promedio por
 * estudiante, no ingrese el valor, si se debe autogenerar) .
 *
 * Promedio del ciclo, del paralelo C. Listado de estudiantes con su nota por
 * encima del promedio. Listado de estudiantes con su nota por debajo del
 * promedio. Estudiante con la mejor calificación. Estudiante con la
 * calificación más baja.
 *
 * @author Jeremy Castillo, Leandro Naula
 * @version 1.0
 */
public class Ejercicio07_PromedioCiclo {
    public static void main(String[] args) {
        Random ale = new Random();
        double[] notas = new double[24];
        double suma = 0, promedio, mayor = 0, menor = 10;
        int iMayor = 0, iMenor = 0;
        for (int i = 0; i < notas.length; i++) {
            notas[i] = ale.nextInt(1001) / 100.0;
            suma = suma + notas[i];
            if (notas[i] > mayor) {
                mayor = notas[i];
                iMayor = i;
            }
            if (notas[i] < menor) {
                menor = notas[i];
                iMenor = i;
            }
        }
        promedio = suma / notas.length;
        System.out.printf("Promedio del paralelo C: %.2f%n", promedio);
        System.out.println("\n-------ESTUDIANTES POR ENCIMA DEL PROMEDIO-------");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > promedio) {
                System.out.println("Estudiante " + (i + 1) + " ---> Nota: " + notas[i]);
            }
        }
        System.out.println("\n-------ESTUDIANTES POR DEBAJO DEL PROMEDIO-------");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < promedio) {
                System.out.println("Estudiante " + (i + 1) + " ---> Nota: " + notas[i]);
            }
        }
        System.out.println("\n-------MEJOR CALIFICACION-------");
        System.out.println("Estudiante " + (iMayor + 1) + " ---> Nota: " + mayor);
        System.out.println("\n-------PEOR CALIFICACION-------");
        System.out.println("Estudiante " + (iMenor + 1) + " ---> Nota: " + menor);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * compile-single:
run-single:
Promedio del paralelo C: 4,15

-------ESTUDIANTES POR ENCIMA DEL PROMEDIO-------
Estudiante 1 ---> Nota: 6.49
Estudiante 2 ---> Nota: 4.37
Estudiante 5 ---> Nota: 6.38
Estudiante 7 ---> Nota: 9.83
Estudiante 9 ---> Nota: 6.02
Estudiante 12 ---> Nota: 6.22
Estudiante 18 ---> Nota: 6.2
Estudiante 20 ---> Nota: 7.72
Estudiante 21 ---> Nota: 8.3
Estudiante 24 ---> Nota: 8.16

-------ESTUDIANTES POR DEBAJO DEL PROMEDIO-------
Estudiante 3 ---> Nota: 1.37
Estudiante 4 ---> Nota: 2.4
Estudiante 6 ---> Nota: 3.17
Estudiante 8 ---> Nota: 1.34
Estudiante 10 ---> Nota: 1.29
Estudiante 11 ---> Nota: 3.3
Estudiante 13 ---> Nota: 2.85
Estudiante 14 ---> Nota: 1.9
Estudiante 15 ---> Nota: 0.91
Estudiante 16 ---> Nota: 2.23
Estudiante 17 ---> Nota: 3.5
Estudiante 19 ---> Nota: 3.33
Estudiante 22 ---> Nota: 0.67
Estudiante 23 ---> Nota: 1.65

-------MEJOR CALIFICACION-------
Estudiante 7 ---> Nota: 9.83

-------PEOR CALIFICACION-------
Estudiante 22 ---> Nota: 0.67
BUILD SUCCESSFUL (total time: 1 second)
 */
