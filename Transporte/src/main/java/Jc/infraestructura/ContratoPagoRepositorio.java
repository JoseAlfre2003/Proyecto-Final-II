package Jc.infraestructura;

import Jc.dominio.Contrato_pago;
import java.util.List;

public interface ContratoPagoRepositorio {
    public List<Contrato_pago> getAll();
}
