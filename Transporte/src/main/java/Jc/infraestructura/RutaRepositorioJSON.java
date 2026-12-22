package Jc.infraestructura;

import Jc.dominio.Ruta;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class RutaRepositorioJSON implements RutaRepositorio {
    private String nombreArchivo;

    public RutaRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Ruta> getAll() {
        List<Ruta> lista = new ArrayList<>();
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonArray datos = raiz.getAsJsonArray("rutas");

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                lista.add(new Ruta(
                    campos.get("codigo_ruta").getAsString(),
                    campos.get("nombre_ruta").getAsString(),
                    campos.get("destino_inicio").getAsString(),
                    campos.get("destino_final").getAsString(),
                    campos.get("horario").getAsString()
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer archivo JSON de Rutas: " + e.getMessage(), e);
        }
    }
}
