package Excepciones;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class LecturaArchivoTryWithResources {

    public static void main(String[] args) {
        String ruta = "archivo_try_with_resources.txt"; // se puede cambiar por la ruta deseada

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            System.out.println("Leyendo archivo '" + ruta + "':");
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error de E/S al leer el archivo: " + e.getMessage());
        }
    }
}
