package Jc.presentacion;

import Jc.dominio.*;
import java.util.List;

public interface TransporteSalida {
    public void mostrar(
        List<Usuarios> usuarios,
        List<Institucion> instituciones,
        List<Ruta> rutas,
        List<Asistencia> asistencias,
        List<Contrato_pago> contratos
    );
}
