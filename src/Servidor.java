import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Servidor {
    public static void main(String[] args) {
        try {
            // 1. Crear una instancia de la implementación remota
            Calculadora calc = new CalculadoraImpl();

            // 2. Crear el registro RMI en el puerto 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // 3. "Publicar" el objeto remoto con un nombre
            registry.rebind("Calculadora", calc);

            System.out.println("✅ Servidor RMI listo y esperando peticiones...");

        } catch (Exception e) {
            System.err.println("Error en el servidor: " + e.toString());
            e.printStackTrace();
        }
    }
}
