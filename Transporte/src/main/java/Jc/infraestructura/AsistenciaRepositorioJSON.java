package Jc.infraestructura;

import Jc.dominio.Asistencia;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class AsistenciaRepositorioJSON implements AsistenciaRepositorio {
    private String nombreArchivo;

    public AsistenciaRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Asistencia> getAll() {
        List<Asistencia> lista = new ArrayList<>();
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonArray datos = raiz.getAsJsonArray("asistencia");

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                lista.add(new Asistencia(
                    campos.get("cedula_usuario").getAsString(),
                    campos.get("codigo_ruta").getAsString(),
                    campos.get("fecha").getAsString(),
                    campos.get("hora_abordaje").getAsString(),
                    campos.get("estado").getAsString()
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer archivo JSON de Asistencia: " + e.getMessage(), e);
        }
    }
}
