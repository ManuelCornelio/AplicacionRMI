import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

/**
 * Implementación de la interfaz remota Calculadora.
 * Extiende UnicastRemoteObject para convertirse en un objeto remoto.
 */
public class CalculadoraImpl extends UnicastRemoteObject implements Calculadora {

    /**
     * El constructor debe lanzar RemoteException, como lo requiere el constructor
     * de la superclase UnicastRemoteObject.
     */
    protected CalculadoraImpl() throws RemoteException {
        super();
    }

    @Override
    public int sumar(int a, int b) throws RemoteException {
        System.out.println("Servidor: Recibida petición para sumar " + a + " + " + b);
        return a + b;
    }

    @Override
    public int restar(int a, int b) throws RemoteException {
        System.out.println("Servidor: Recibida petición para restar " + a + " - " + b);
        return a - b;
    }

    @Override
    public int multiplicar(int a, int b) throws RemoteException {
        System.out.println("Servidor: Recibida petición para multiplicar " + a + " * " + b);
        return a * b;
    }

    @Override
    public double dividir(int a, int b) throws RemoteException {
        System.out.println("Servidor: Recibida petición para dividir " + a + " / " + b);
        if (b == 0) {
            throw new RemoteException("Error: No se puede dividir por cero.");
        }
        return (double) a / b;
    }
}
