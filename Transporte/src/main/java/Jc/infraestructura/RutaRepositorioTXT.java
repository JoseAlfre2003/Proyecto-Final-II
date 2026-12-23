package Jc.infraestructura;

import Jc.dominio.Ruta;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class RutaRepositorioTXT implements RutaRepositorio {
    private String archivo;

    public RutaRepositorioTXT(String archivo) {
        this.archivo = archivo;
    }

    @Override
    public List<Ruta> getAll() {
        List<Ruta> lista = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(archivo));
            for (String linea : lineas) {
                if (!linea.trim().isEmpty()) {
                    String[] p = linea.split("\\|");
                    // p[0]=codigo_ruta, p[1]=nombre_ruta, p[2]=destino_inicio, p[3]=destino_final, p[4]=horario
                    Ruta ruta = new Ruta(p[0], p[1], p[2], p[3], p[4]);
                    lista.add(ruta);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al leer TXT de rutas: " + archivo, e);
        }
        return lista;
    }
}
