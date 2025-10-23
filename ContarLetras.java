// Programa simple para contar letras de una frase
@SuppressWarnings("java:S1220") // Ignorar regla de paquete para proyecto simple


import java.util.Scanner;
import java.util.logging.Logger; // Corrección S106: Importar Logger

public class ContarLetras {
    // Corrección S1118: Constructor privado para evitar instanciación
    private ContarLetras() {
        // Constructor privado para evitar instanciación de clase utilitaria
    }
    
    // Corrección S106: Declarar logger estático para la clase
    private static final Logger logger = Logger.getLogger(ContarLetras.class.getName());
    
    public static void main(String[] args) {
        
        // Crear objeto Scanner para leer entrada del usuario
        Scanner scanner = new Scanner(System.in);
        
        // Pedir al usuario que ingrese una frase
        // Corrección S106: Reemplazar System.out.print con logger.info
        logger.info("Ingrese una frase: ");
        String frase = scanner.nextLine();
        
        // Validar que la entrada no esté vacía y contenga solo letras
        if (frase.trim().isEmpty()) {
            // Corrección S106: Reemplazar System.out.println con logger.warning
            logger.warning("La entrada está vacía");
        } else if (frase.matches("[a-zA-Z]+")) {
            // Contar las letras
            int cantidad = frase.length();
            // Corrección S2629: Usar concatenación simple
            logger.info("Número de letras: " + cantidad);
        } else {
            // Corrección S106: Reemplazar System.out.println con logger.warning
            logger.warning("La entrada no es válida. Debe contener solo letras.");
        }
        
        // Cerrar el scanner
        scanner.close();
    }
}
