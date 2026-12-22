package Jc.infraestructura;

import Jc.dominio.Usuarios;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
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
}

