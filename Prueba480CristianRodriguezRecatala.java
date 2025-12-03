package PqPrueba480;

import java.util.Scanner;

public class Prueba480CristianRodriguezRecatala {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numAsignaturas = 1;
        int nVecesNota = 0;
        int asignturaSuspensa = 0;

        double nota;
        double media;
        double sumaNotas = 0.00;

        String listaNotas = "";
        String resultadoFinal = "SUSPENDIDO";

        do {
            System.out.print("¿Cuantas asignaturas tienes? "
                    + "(entre 1 y 10): \n");
            numAsignaturas = teclado.nextInt();
            if (!((numAsignaturas >= 1) && (numAsignaturas <= 10))) {
                System.out.println("------------------¡ERROR!------------------"
                        + " \n ");
            }

        } while ((numAsignaturas < 1) || (numAsignaturas > 10));

        do {
            System.out.print("¿Qué notas tienes? (0 al 10): ");
            nota = teclado.nextDouble();

            if (!((nota >= 0.00) && (nota <= 10.00))) {
                System.out.println("La nota no está entre 0 y 10");

            } else {
                nVecesNota = nVecesNota + 1;
                listaNotas = listaNotas + nota + ", ";
                sumaNotas = sumaNotas + nota;

                if (nota < 5) {
                    asignturaSuspensa = asignturaSuspensa + 1;
                }
            }

        } while (((nota < 0) || (nota > 10)) || (numAsignaturas > nVecesNota));

        media = sumaNotas / nVecesNota;

        if ((media >= 5) && (asignturaSuspensa < 2)) {
            resultadoFinal = "APROBADO";
        }

        System.out.println("Estas son tus notas: " + listaNotas + "\b\b");
        System.out.printf("Nota media: %.2f. \n", media);
        System.out.println("Asignaturas suspensas: " + asignturaSuspensa);
        System.out.println("Resultado final: " + resultadoFinal);
    }

}
