package cuadrado_magico.Client;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

import cuadrado_magico.Interface.cmInterface;

public class cmClient {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            int n;

            do {
                System.out.print("Ingrese el tamaño del cuadrado mágico (n x n, n impar): ");
                n = scanner.nextInt();

                if (n % 2 == 0) {
                    System.out.println("El número debe ser impar. Inténtelo de nuevo.");
                }
            } while (n % 2 == 0);


            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            cmInterface obj = (cmInterface) registry.lookup("CuadradoMagico");

            obj.llenarCuadrado(n);

            int[][] cuadrado = obj.mostrarCuadrado();

            System.out.println("\nCuadrado Mágico de tamaño " + n + "x" + n + ":\n");

            n = cuadrado.length;
            int[] sumaFilas = obj.obtenerSumaFilas();
            int[] sumaColumnas = obj.obtenerSumaColumnas();
            int sumaDiagonal = obj.obtenerSumaDiagonal();

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.printf("%4d", cuadrado[i][j]);
                }
                System.out.printf("  | %4d", sumaFilas[i]);
                System.out.println();
            }

            for (int i = 0; i < n * 4 + 6; i++) {
                System.out.printf("-");
            }
            System.out.println();

            for (int j = 0; j < n; j++) {
                System.out.printf("%4d", sumaColumnas[j]);
            }

            System.out.println("\n Diagonal principal: " + sumaDiagonal);

            boolean esMagico = obj.esCuadradoMagico();
            if (esMagico) {
                System.out.println("\nEl cuadrado es mágico.");
            } else {
                System.out.println("\nEl cuadrado no es mágico.");
            }

            scanner.close();
        } catch (Exception e) {
            System.err.println("Error en el cliente: " + e.toString());
            e.printStackTrace();
        }
    }
}
