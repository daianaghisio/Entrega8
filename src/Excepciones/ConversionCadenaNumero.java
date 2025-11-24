
package Excepciones;

import java.util.Scanner;

public class ConversionCadenaNumero {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Ingrese un número entero: ");
            String texto = scanner.nextLine();
            int numero = Integer.parseInt(texto);
            System.out.println("Número ingresado: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: el texto ingresado no es un número entero válido.");
        } finally {
            scanner.close();
            System.out.println("Fin del programa ConversionCadenaNumero.");
        }
    }
}
