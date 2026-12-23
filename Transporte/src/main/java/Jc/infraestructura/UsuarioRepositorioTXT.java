package Jc.infraestructura;

import Jc.dominio.Usuarios;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UsuarioRepositorioTXT implements UsuarioRepositorio {
    private String archivo;

    public UsuarioRepositorioTXT(String archivo) {
        this.archivo = archivo;
    }

    @Override
    public List<Usuarios> getAll() {
        List<Usuarios> lista = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(archivo));
            for (String linea : lineas) {
                if (!linea.trim().isEmpty()) {
                    String[] p = linea.split("\\|");
                    int edad = Integer.parseInt(p[2].trim());
                    String estado = (p.length > 5) ? p[5] : "Activo";
                    Usuarios u = new Usuarios(p[0], p[1], edad, p[3], p[4], estado);
                    lista.add(u);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al leer TXT de usuarios: " + archivo, e);
        }
        return lista;
    }

    // Consultar si existe un usuario por cédula en el archivo TXT
    public boolean existe(String cedula) {
        for (Usuarios u : getAll()) {
            if (u.getCedula().equals(cedula)) {
                return true;
            }
        }
        return false;
    }

    // Grabar un nuevo usuario al final del archivo TXT
    @Override
    public boolean grabar(Usuarios u) {
        if (existe(u.getCedula())) {
            throw new RuntimeException("La cédula del usuario ya existe en el archivo TXT");
        }
        try {
            String estado = (u.getEstado() != null) ? u.getEstado() : "Activo";
            String linea = u.getUsuario() + "|" +
                           u.getCedula() + "|" +
                           u.getEdad() + "|" +
                           u.getRuta() + "|" +
                           u.getRegistro_de_pago() + "|" +
                           estado;

            Files.write(
                Paths.get(archivo),
                Collections.singletonList(linea),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error al grabar usuario en TXT: " + archivo, e);
        }
    }
}
