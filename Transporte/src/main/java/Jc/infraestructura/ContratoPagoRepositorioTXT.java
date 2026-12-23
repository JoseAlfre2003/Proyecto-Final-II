package Jc.infraestructura;

import Jc.dominio.Contrato_pago;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ContratoPagoRepositorioTXT implements ContratoPagoRepositorio {
    private String archivo;

    public ContratoPagoRepositorioTXT(String archivo) {
        this.archivo = archivo;
    }

    @Override
    public List<Contrato_pago> getAll() {
        List<Contrato_pago> lista = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(archivo));
            for (String linea : lineas) {
                if (!linea.trim().isEmpty()) {
                    String[] p = linea.split("\\|");
                    // p[0]=numero_contrato, p[1]=cedula_usuario, p[2]=monto_mensual, p[3]=fecha_pago, p[4]=estado_pago
                    Contrato_pago contrato = new Contrato_pago(p[0], p[1], p[2], p[3], p[4]);
                    lista.add(contrato);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al leer TXT de contratos: " + archivo, e);
        }
        return lista;
    }
}
