package Jc.infraestructura;

import Jc.dominio.Configuracion;
import Jc.dominio.Contrato_pago;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContratoPagoRepositorioDB implements ContratoPagoRepositorio {
    private Configuracion config;

    public ContratoPagoRepositorioDB(Configuracion config) {
        this.config = config;
    }

    @Override
    public List<Contrato_pago> getAll() {
        List<Contrato_pago> lista = new ArrayList<>();
        String sql = "SELECT numero_contrato, cedula_usuario, monto_mensual, fecha_pago, estado_pago FROM contrato_pago";

        try (Connection conn = DriverManager.getConnection(config.getDbUrl(), config.getDbUsuario(), config.getDbClave());
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Contrato_pago(
                    rs.getString("numero_contrato"),
                    rs.getString("cedula_usuario"),
                    rs.getString("monto_mensual"),
                    rs.getString("fecha_pago"),
                    rs.getString("estado_pago")
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer Contrato y Pago desde MySQL: " + e.getMessage(), e);
        }
    }
}
