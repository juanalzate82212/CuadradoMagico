package cuadrado_magico.Server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import cuadrado_magico.Implement.cmImplement;

public class cmServer {
    public static void main(String[] args) {
        try {
            cmImplement obj = new cmImplement();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("CuadradoMagico", obj);
            System.out.println("Servidor listo...");
        } catch (Exception e) {
            System.err.println("Error en el servidor: " + e.toString());
            e.printStackTrace();
        }
    }
}
