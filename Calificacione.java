// Luis Nuñez 42611064

import java.util.Scanner;

public class Calificacione {
    public static void main(String[] args) {
        String nombre;
        int edad;
        double calificacion;
        String estado = null;
        String clasificacionEdad;
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 3; i++) {
            System.out.println("==========================================");
            System.out.println("          Ingresando datos usuario " + i);
            System.out.println("==========================================");
            System.out.println("Ingrese su nombre:");
            nombre = sc.nextLine();
            System.out.println("Ingrese su edad:");
            edad = sc.nextInt();
            do {
                System.out.println("Ingrese su calificación (0 - 100):");
                calificacion = sc.nextDouble();
                if (calificacion < 0 || calificacion > 100) {
                    System.out.println("Calificación no valida. Debe estar entre 0 y 100.");
                }
            } while (calificacion < 0 || calificacion > 100);
            sc.nextLine();
            if (edad >= 18) {
                clasificacionEdad = "Mayor de edad";
            } else {
                clasificacionEdad = "Menor de edad";
            }
            if (calificacion >= 90) {
                estado = "Excelente";
            } else if (calificacion >= 80) {
                estado = "Muy Bueno";
            } else if (calificacion >= 70) {
                estado = "Bueno";
            } else if (calificacion >= 60) {
                estado = "Regular";
            } else {
                estado = "Reprobado";
            }
            System.out.println("--------------------------------------------------");
            System.out.println("El nombre del estudiante es:         " + nombre);
            System.out.println("Edad:                                " + edad + " (" + clasificacionEdad + ")");
            System.out.println("La calificación del estudiante es:   " + calificacion + " / " + estado);
            System.out.println("--------------------------------------------------");
        }

        sc.close();
    }
}