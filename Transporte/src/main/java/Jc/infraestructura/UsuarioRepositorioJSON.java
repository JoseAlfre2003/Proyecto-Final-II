package Jc.infraestructura;

import Jc.dominio.Usuarios;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class UsuarioRepositorioJSON implements UsuarioRepositorio {
    private String nombreArchivo;

    public UsuarioRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Usuarios> getAll() {
        List<Usuarios> lista = new ArrayList<>();
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonArray datos = raiz.getAsJsonArray("usuarios");

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();
                JsonObject pago = campos.getAsJsonObject("registro_pago");

                lista.add(new Usuarios(
                    campos.get("usuario").getAsString(),
                    campos.get("cedula").getAsString(),
                    String.valueOf(campos.get("edad").getAsInt()),
                    campos.get("ruta").getAsString(),
                    pago.get("estado").getAsString()
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer archivo JSON de Usuarios: " + e.getMessage(), e);
        }
    }

    // Consultar si existe un usuario por cédula en el JSON
    public boolean existe(String cedula) {
        for (Usuarios u : getAll()) {
            if (u.getCedula().equals(cedula)) {
                return true;
            }
        }
        return false;
    }

    // Grabar un nuevo usuario en el archivo JSON
    @Override
    public boolean grabar(Usuarios u) {
        if (existe(u.getCedula())) {
            throw new RuntimeException("La cédula del usuario ya existe en el archivo JSON");
        }
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonArray datos = raiz.getAsJsonArray("usuarios");

            // Crear el objeto JSON del nuevo usuario respetando tu estructura
            JsonObject nuevoUsuario = new JsonObject();
            nuevoUsuario.addProperty("usuario", u.getUsuario());
            nuevoUsuario.addProperty("cedula", u.getCedula());
            nuevoUsuario.addProperty("edad", Integer.parseInt(u.getEdad().trim()));
            nuevoUsuario.addProperty("ruta", u.getRuta());

            // Crear el objeto anidado registro_pago
            JsonObject pago = new JsonObject();
            pago.addProperty("estado", u.getRegistro_de_pago());
            nuevoUsuario.add("registro_pago", pago);

            // Agregarlo al arreglo y guardar formateado en el archivo
            datos.add(nuevoUsuario);
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            Files.writeString(Path.of(nombreArchivo), gson.toJson(raiz));

            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error al grabar usuario en JSON: " + e.getMessage(), e);
        }
    }
}
