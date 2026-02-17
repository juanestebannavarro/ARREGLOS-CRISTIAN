package ARREGLOS;

public class EJERCICIO_3 {
    public static void main(String[] args) {
        int[] precios = {2000, 5000, 3000, 7000};
        int mayor = precios[0];

        for (int i = 1; i < precios.length; i++) {
            if (precios[i] > mayor) {
                mayor = precios[i];
            }
        }

        System.out.println("El precio mayor es: " + mayor);
    }
}


// EJERCICIO: Número mayor
