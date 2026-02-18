import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FrecuenciaPalabras {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HashMap<String, Integer> frecuencia = new HashMap<>();

        System.out.println("Introduce un texto:");
        String texto = scanner.nextLine();

        texto = texto.toLowerCase();

        texto = texto.replaceAll("[.,;:!?]", "");

        String[] palabras = texto.split(" ");

        for (String palabra : palabras) {

            if (frecuencia.containsKey(palabra)) {
                int contador = frecuencia.get(palabra);
                frecuencia.put(palabra, contador + 1);
            } else {
                frecuencia.put(palabra, 1);
            }
        }

        System.out.println("\nFrecuencia de palabras:");
        for (Map.Entry<String, Integer> entrada : frecuencia.entrySet()) {
            System.out.println(entrada.getKey() + " -> " + entrada.getValue());
        }

        scanner.close();
    }
}
