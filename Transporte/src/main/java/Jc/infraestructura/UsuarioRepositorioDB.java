package Jc.infraestructura;

import Jc.dominio.Configuracion;
import Jc.dominio.Usuarios;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositorioDB implements UsuarioRepositorio {
    private Configuracion config;

    public UsuarioRepositorioDB(Configuracion config) {
        this.config = config;
    }

    @Override
    public List<Usuarios> getAll() {
        List<Usuarios> lista = new ArrayList<>();
        String sql = "SELECT usuario, cedula, edad, ruta, registro_de_pago FROM usuarios";

        try (Connection conn = DriverManager.getConnection(config.getDbUrl(), config.getDbUsuario(), config.getDbClave());
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Usuarios(
                    rs.getString("usuario"),
                    rs.getString("cedula"),
                    rs.getString("edad"),
                    rs.getString("ruta"),
                    rs.getString("registro_de_pago")
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer Usuarios desde MySQL: " + e.getMessage(), e);
        }
    }
}
