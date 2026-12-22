package Jc.infraestructura;

import Jc.dominio.Configuracion;
import Jc.dominio.Institucion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InstitucionRepositorioDB implements InstitucionRepositorio {
    private Configuracion config;

    public InstitucionRepositorioDB(Configuracion config) {
        this.config = config;
    }

    @Override
    public List<Institucion> getAll() {
        List<Institucion> lista = new ArrayList<>();
        String sql = "SELECT institucion, cedula_usuario, destino_inicio, destino_final, horario FROM instituciones";

        try (Connection conn = DriverManager.getConnection(config.getDbUrl(), config.getDbUsuario(), config.getDbClave());
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Institucion(
                    rs.getString("institucion"),
                    rs.getString("cedula_usuario"),
                    rs.getString("destino_inicio"),
                    rs.getString("destino_final"),
                    rs.getString("horario")
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer Instituciones desde MySQL: " + e.getMessage(), e);
        }
    }
}
