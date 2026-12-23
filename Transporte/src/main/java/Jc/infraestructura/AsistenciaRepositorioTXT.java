package Jc.infraestructura;

import Jc.dominio.Asistencia;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class AsistenciaRepositorioTXT implements AsistenciaRepositorio {
    private String archivo;

    public AsistenciaRepositorioTXT(String archivo) {
        this.archivo = archivo;
    }

    @Override
    public List<Asistencia> getAll() {
        List<Asistencia> lista = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(archivo));
            for (String linea : lineas) {
                if (!linea.trim().isEmpty()) {
                    String[] p = linea.split("\\|");
                    // p[0]=cedula_usuario, p[1]=codigo_ruta, p[2]=fecha, p[3]=hora_abordaje, p[4]=estado
                    Asistencia asist = new Asistencia(p[0], p[1], p[2], p[3], p[4]);
                    lista.add(asist);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al leer TXT de asistencias: " + archivo, e);
        }
        return lista;
    }
}
