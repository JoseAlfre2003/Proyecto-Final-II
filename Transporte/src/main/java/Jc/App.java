
package Jc;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class App {
    public static void main(String[] args) {
        File carpetaActual = new File(".");
        File archivoEncontrado = null;

        // 1. Busca cualquier archivo que empiece por "usuarios" sin importar su extensión
        File[] archivos = carpetaActual.listFiles();
        if (archivos != null) {
            for (File f : archivos) {
                if (f.isFile() && f.getName().toLowerCase().startsWith("usuarios")) {
                    archivoEncontrado = f;
                    break;
                }
            }
        }

        if (archivoEncontrado == null) {
            System.out.println("No se encontró ningún archivo llamado 'usuarios' en la carpeta Transporte.");
            return;
        }

        System.out.println("=== SISTEMA DE TRANSPORTE ===");
        System.out.println("Archivo cargado: " + archivoEncontrado.getName() + "\n");

        try {
            // 2. Lee el contenido del archivo con soporte para tildes y eñes
            String contenido = Files.readString(archivoEncontrado.toPath(), StandardCharsets.UTF_8);

            // 3. Intenta leerlo como JSON usando la estructura de usuarios y registro_pago
            try {
                JsonObject raiz = new Gson().fromJson(contenido, JsonObject.class);
                JsonArray usuarios = raiz.getAsJsonArray("usuarios");

                for (JsonElement item : usuarios) {
                    JsonObject u = item.getAsJsonObject();
                    JsonObject pago = u.getAsJsonObject("registro_pago");

                    System.out.println("Usuario: " + u.get("usuario").getAsString());
                    System.out.println("Cédula: " + u.get("cedula").getAsString());
                    System.out.println("Edad: " + u.get("edad").getAsInt());
                    System.out.println("Ruta: " + u.get("ruta").getAsString());
                    System.out.println("Fecha de pago: " + pago.get("fecha_pago").getAsString());
                    System.out.println("Estado de pago: " + pago.get("estado").getAsString());
                    System.out.println("--------------------------------------------------");
                }
            } catch (Exception e) {
                // 4. Si el archivo no tiene formato JSON, lo imprime como texto normal
                System.out.println("Contenido del archivo (texto plano):");
                System.out.println(contenido);
            }

        } catch (Exception e) {
            System.out.println("Error al abrir el archivo: " + e.getMessage());
        }
    }
}
