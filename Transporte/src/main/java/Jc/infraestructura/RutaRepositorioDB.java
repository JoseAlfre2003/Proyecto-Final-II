package Jc.infraestructura;

import Jc.dominio.Configuracion;
import Jc.dominio.Ruta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RutaRepositorioDB implements RutaRepositorio {
    private Configuracion config;

    public RutaRepositorioDB(Configuracion config) {
        this.config = config;
    }

    @Override
    public List<Ruta> getAll() {
        List<Ruta> lista = new ArrayList<>();
        String sql = "SELECT codigo_ruta, nombre_ruta, destino_inicio, destino_final, horario FROM rutas";

        try (Connection conn = DriverManager.getConnection(config.getDbUrl(), config.getDbUsuario(), config.getDbClave());
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Ruta(
                    rs.getString("codigo_ruta"),
                    rs.getString("nombre_ruta"),
                    rs.getString("destino_inicio"),
                    rs.getString("destino_final"),
                    rs.getString("horario")
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer Rutas desde MySQL: " + e.getMessage(), e);
        }
    }
}
