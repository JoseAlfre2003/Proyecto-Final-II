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

    // Consultar si existe un usuario por cédula en la base de datos
    public boolean existe(String cedula) {
        String sql = "SELECT 1 FROM usuarios WHERE cedula = ?";
        try (Connection conn = DriverManager.getConnection(config.getDbUrl(), config.getDbUsuario(), config.getDbClave());
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cedula);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al verificar existencia en MySQL: " + e.getMessage(), e);
        }
    }

    // Grabar un usuario en la base de datos
    @Override
    public boolean grabar(Usuarios u) {
        if (existe(u.getCedula())) {
            throw new RuntimeException("La cédula del usuario ya existe en la base de datos");
        }
        String sqlGrabar = "INSERT INTO usuarios (usuario, cedula, edad, ruta, registro_de_pago) VALUES (?, ?, ?, ?, ?);";
        try (Connection conn = DriverManager.getConnection(config.getDbUrl(), config.getDbUsuario(), config.getDbClave());
             PreparedStatement stm = conn.prepareStatement(sqlGrabar)) {

            stm.setString(1, u.getUsuario());
            stm.setString(2, u.getCedula());
            stm.setString(3, u.getEdad());
            stm.setString(4, u.getRuta());
            stm.setString(5, u.getRegistro_de_pago());

            int noFilas = stm.executeUpdate();
            return noFilas > 0;
        } catch (Exception e) {
            String mensaje = "Error al grabar un nuevo usuario en la DB";
            throw new RuntimeException(mensaje, e);
        }
    }
}
