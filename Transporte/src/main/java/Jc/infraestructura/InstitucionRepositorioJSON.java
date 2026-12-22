package Jc.infraestructura;

import Jc.dominio.Institucion;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class InstitucionRepositorioJSON implements InstitucionRepositorio {
    private String nombreArchivo;

    public InstitucionRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Institucion> getAll() {
        List<Institucion> lista = new ArrayList<>();
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonArray datos = raiz.getAsJsonArray("instituciones");

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                lista.add(new Institucion(
                    campos.get("institucion").getAsString(),
                    campos.get("cedula_usuario").getAsString(),
                    campos.get("destino_inicio").getAsString(),
                    campos.get("destino_final").getAsString(),
                    campos.get("horario").getAsString()
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer archivo JSON de Instituciones: " + e.getMessage(), e);
        }
    }
}
