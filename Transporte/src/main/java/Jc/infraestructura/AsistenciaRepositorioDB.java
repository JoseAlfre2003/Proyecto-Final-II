package Jc.infraestructura;

import Jc.dominio.Asistencia;
import Jc.dominio.Configuracion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsistenciaRepositorioDB implements AsistenciaRepositorio {
    private Configuracion config;

    public AsistenciaRepositorioDB(Configuracion config) {
        this.config = config;
    }

    @Override
    public List<Asistencia> getAll() {
        List<Asistencia> lista = new ArrayList<>();
        String sql = "SELECT cedula_usuario, codigo_ruta, fecha, hora_abordaje, estado FROM asistencia";

        try (Connection conn = DriverManager.getConnection(config.getDbUrl(), config.getDbUsuario(), config.getDbClave());
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Asistencia(
                    rs.getString("cedula_usuario"),
                    rs.getString("codigo_ruta"),
                    rs.getString("fecha"),
                    rs.getString("hora_abordaje"),
                    rs.getString("estado")
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer Asistencia desde MySQL: " + e.getMessage(), e);
        }
    }
}
