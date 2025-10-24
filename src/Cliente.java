import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Cliente {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // 1. Obtener el registro RMI del servidor
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // 2. Buscar el objeto remoto en el registro
            Calculadora calc = (Calculadora) registry.lookup("Calculadora");
            System.out.println("✅ Cliente conectado al servidor de Calculadora RMI.");

            while (true) {
                int opcion;
                // Bucle para asegurar que se elija una opción válida
                do {
                    System.out.println("\n--- Calculadora RMI ---");
                    System.out.println("1. Sumar");
                    System.out.println("2. Restar");
                    System.out.println("3. Multiplicar");
                    System.out.println("4. Dividir");
                    System.out.println("5. Salir");
                    System.out.print("Seleccione una opción: ");

                    try {
                        opcion = scanner.nextInt();
                        if (opcion < 1 || opcion > 5) {
                            System.err.println("Error: Opción no válida. Por favor, elija un número entre 1 y 5.");
                        }
                    } catch (InputMismatchException e) {
                        System.err.println("Error: Entrada inválida. Por favor, ingrese un número.");
                        scanner.next(); // Limpiar el buffer del scanner para evitar un bucle infinito
                        opcion = 0; // Asignar un valor inválido para que el bucle continúe
                    }
                } while (opcion < 1 || opcion > 5);

                if (opcion == 5) {
                    System.out.println("Saliendo...");
                    break;
                }

                // --- Validación para el primer número ---
                System.out.print("Ingrese el primer número: ");
                String inputA = scanner.next();
                if (inputA.length() > 1 && inputA.startsWith("0")) {
                    System.err.println("Error: La entrada no puede comenzar con cero si tiene más de un dígito. Volviendo al menú.");
                    continue;
                }

                // --- Validación para el segundo número ---
                System.out.print("Ingrese el segundo número: ");
                String inputB = scanner.next();
                if (inputB.length() > 1 && inputB.startsWith("0")) {
                    System.err.println("Error: La entrada no puede comenzar con cero si tiene más de un dígito. Volviendo al menú.");
                    continue;
                }

                int a, b;
                try {
                    a = Integer.parseInt(inputA);
                    b = Integer.parseInt(inputB);
                } catch (NumberFormatException e) {
                    System.err.println("Error: Ingrese solo números enteros válidos. Volviendo al menú.");
                    continue;
                }

                switch (opcion) {
                    case 1:
                        System.out.println("Resultado de la suma: " + calc.sumar(a, b));
                        break;
                    case 2:
                        System.out.println("Resultado de la resta: " + calc.restar(a, b));
                        break;
                    case 3:
                        System.out.println("Resultado de la multiplicación: " + calc.multiplicar(a, b));
                        break;
                    case 4:
                        try {
                            System.out.println("Resultado de la división: " + calc.dividir(a, b));
                        } catch (Exception e) {
                            System.err.println("Error remoto: " + e.getMessage());
                        }
                        break;
                    default:
                        // Esta comprobación ya se hace arriba, pero se deja por seguridad.
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            }

        } catch (Exception e) {
            System.err.println("Error en el cliente: " + e.toString());
            e.printStackTrace();
        }
    }
}
