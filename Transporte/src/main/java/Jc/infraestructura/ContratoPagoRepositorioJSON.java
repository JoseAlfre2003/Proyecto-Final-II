package Jc.infraestructura;

import Jc.dominio.Contrato_pago;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class ContratoPagoRepositorioJSON implements ContratoPagoRepositorio {
    private String nombreArchivo;

    public ContratoPagoRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Contrato_pago> getAll() {
        List<Contrato_pago> lista = new ArrayList<>();
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonObject raiz = JsonParser.parseString(contenido).getAsJsonObject();
            JsonArray datos = raiz.getAsJsonArray("contrato_pago");

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                lista.add(new Contrato_pago(
                    campos.get("numero_contrato").getAsString(),
                    campos.get("cedula_usuario").getAsString(),
                    campos.get("monto_mensual").getAsString(),
                    campos.get("fecha_pago").getAsString(),
                    campos.get("estado_pago").getAsString()
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer archivo JSON de Contrato y Pago: " + e.getMessage(), e);
        }
    }
}
