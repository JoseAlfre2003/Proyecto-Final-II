package Jc.dominio;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;

public class Configuracion {
    private String repositorio;
    private String salida;
    private String dbUrl;
    private String dbUsuario;
    private String dbClave;
    private String archivoUsuarios;
    private String archivoInstituciones;
    private String archivoRutas;
    private String archivoAsistencia;
    private String archivoContratoPago;

    public Configuracion(String rutaConfig) {
        try {
            String contenido = Files.readString(Path.of(rutaConfig));
            JsonObject json = JsonParser.parseString(contenido).getAsJsonObject();

            this.repositorio = json.get("repositorio").getAsString();
            this.salida = json.get("salida").getAsString();
            this.dbUrl = json.get("dbUrl").getAsString();
            this.dbUsuario = json.get("dbUsuario").getAsString();
            this.dbClave = json.get("dbClave").getAsString();
            this.archivoUsuarios = json.get("archivoUsuarios").getAsString();
            this.archivoInstituciones = json.get("archivoInstituciones").getAsString();
            this.archivoRutas = json.get("archivoRutas").getAsString();
            this.archivoAsistencia = json.get("archivoAsistencia").getAsString();
            this.archivoContratoPago = json.get("archivoContratoPago").getAsString();
        } catch (Exception e) {
            throw new RuntimeException("Error al leer archivo de configuracion: " + e.getMessage(), e);
        }
    }

    public String getRepositorio() { return this.repositorio; }
    public String getSalida() { return this.salida; }
    public String getDbUrl() { return this.dbUrl; }
    public String getDbUsuario() { return this.dbUsuario; }
    public String getDbClave() { return this.dbClave; }
    public String getArchivoUsuarios() { return this.archivoUsuarios; }
    public String getArchivoInstituciones() { return this.archivoInstituciones; }
    public String getArchivoRutas() { return this.archivoRutas; }
    public String getArchivoAsistencia() { return this.archivoAsistencia; }
    public String getArchivoContratoPago() { return this.archivoContratoPago; }
}
