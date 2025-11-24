package Excepciones;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LecturaArchivo {

    public static void main(String[] args) {
        String ruta = "archivo.txt";
        File archivo = new File(ruta);

        try (Scanner scanner = new Scanner(archivo)) {
            System.out.println("Contenido del archivo '" + ruta + "':");
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: el archivo '" + ruta + "' no existe.");
        }
    }
}
