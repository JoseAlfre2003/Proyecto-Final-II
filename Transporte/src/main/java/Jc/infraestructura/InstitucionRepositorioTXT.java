package Jc.infraestructura;

import Jc.dominio.Institucion;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class InstitucionRepositorioTXT implements InstitucionRepositorio {
    private String archivo;

    public InstitucionRepositorioTXT(String archivo) {
        this.archivo = archivo;
    }

    @Override
    public List<Institucion> getAll() {
        List<Institucion> lista = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(archivo));
            for (String linea : lineas) {
                if (!linea.trim().isEmpty()) {
                    String[] p = linea.split("\\|");
                    // p[0]=institucion, p[1]=cedula_usuario, p[2]=destino_inicio, p[3]=destino_final, p[4]=horario
                    Institucion inst = new Institucion(p[0], p[1], p[2], p[3], p[4]);
                    lista.add(inst);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al leer TXT de instituciones: " + archivo, e);
        }
        return lista;
    }
}
