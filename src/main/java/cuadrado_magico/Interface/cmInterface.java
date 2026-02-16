package cuadrado_magico.Interface;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface cmInterface extends Remote {

    void llenarCuadrado(int n) throws RemoteException;

    int[][] mostrarCuadrado() throws RemoteException;
    
    int[] obtenerSumaFilas() throws RemoteException;

    int[] obtenerSumaColumnas() throws RemoteException;
    
    int obtenerSumaDiagonal() throws RemoteException;

    boolean esCuadradoMagico() throws RemoteException;
}
