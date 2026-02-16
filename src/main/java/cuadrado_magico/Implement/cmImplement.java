package cuadrado_magico.Implement;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import cuadrado_magico.Interface.cmInterface;

public class cmImplement extends UnicastRemoteObject implements cmInterface {
    private int[][] cuadrado;
    private int n;

    public cmImplement() throws RemoteException {
        super();
    }

    public void llenarCuadrado(int n) throws RemoteException {
        if (n % 2 == 0) {
            throw new RemoteException("El número debe ser impar.");
        }

        this.n = n;
        cuadrado = new int[n][n];
        int num = 1;
        int row = 0, col = n / 2;

        while (num <= n * n) {
            cuadrado[row][col] = num++;
            int newRow = (row - 1 + n) % n;
            int newCol = (col + 1) % n;

            if (cuadrado[newRow][newCol] != 0) {
                row = (row + 1) % n;
            } else {
                row = newRow;
                col = newCol;
            }
        }
    }

    public int[][] mostrarCuadrado() throws RemoteException {
        return cuadrado;
    }

    public int[] obtenerSumaFilas() throws RemoteException {
        int[] sumaFilas = new int[n];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                sumaFilas[row] += cuadrado[row][col];
            }
        }
        return sumaFilas;
    }

    public int[] obtenerSumaColumnas() throws RemoteException {
        int[] sumaColumnas = new int[n];
        for (int col = 0; col < n; col++) {
            for (int row = 0; row < n; row++) {
                sumaColumnas[col] += cuadrado[row][col];
            }
        }
        return sumaColumnas;
    }

    public int obtenerSumaDiagonal() throws RemoteException {
        int sumaDiagonal = 0;
        for (int i = 0; i < n; i++) {
            sumaDiagonal += cuadrado[i][i];
        }
        return sumaDiagonal;
    }

    public boolean esCuadradoMagico() throws RemoteException {
        if (cuadrado == null) {
            return false;
        }
        
        int sumaReferencia = n * (n * n + 1) / 2;

        int[] sumaFilas = obtenerSumaFilas();
        for (int suma : sumaFilas) {
            if (suma != sumaReferencia) {
                return false;
            }
        }

        int[] sumaColumnas = obtenerSumaColumnas();
        for (int suma : sumaColumnas) {
            if (suma != sumaReferencia) {
                return false;
            }
        }

        int sumaDiagonal = obtenerSumaDiagonal();
        if (sumaDiagonal != sumaReferencia) {
            return false;
        }

        return true;
    }
}
