package ARREGLOS;

public class EJERCICIO_2 {
    public static void main(String[] args) {
        double[] notas = {3.5, 4.0, 2.8, 4.5};
        double suma = 0;

        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }

        double promedio = suma / notas.length;
        System.out.println("El promedio es: " + promedio);
    }
}


// EJERCICIO: Promedio de notas
