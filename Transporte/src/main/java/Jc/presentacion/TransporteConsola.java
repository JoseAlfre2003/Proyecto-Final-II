package Jc.presentacion;

import Jc.dominio.*;
import java.util.List;

public class TransporteConsola implements TransporteSalida {

    @Override
    public void mostrar(
        List<Usuarios> usuarios,
        List<Institucion> instituciones,
        List<Ruta> rutas,
        List<Asistencia> asistencias,
        List<Contrato_pago> contratos
    ) {
        System.out.println("================ USUARIOS ================");
        for (Usuarios u : usuarios) {
            System.out.println(u.getCedula() + " | " + u.getUsuario() + " | Edad: " + u.getEdad() + " | Ruta: " + u.getRuta() + " | Pago: " + u.getRegistro_de_pago());
        }

        System.out.println("\n================ INSTITUCIONES ================");
        for (Institucion i : instituciones) {
            System.out.println(i.getInstitucion() + " | Cedula: " + i.getCedula_usuario() + " | " + i.getDestino_inicio() + " -> " + i.getDestino_final() + " (" + i.getHorario() + ")");
        }

        System.out.println("\n================ RUTAS ================");
        for (Ruta r : rutas) {
            System.out.println("[" + r.getCodigo_ruta() + "] " + r.getNombre_ruta() + " | " + r.getDestino_inicio() + " -> " + r.getDestino_final() + " (" + r.getHorario() + ")");
        }

        System.out.println("\n================ ASISTENCIA ================");
        for (Asistencia a : asistencias) {
            System.out.println("Fecha: " + a.getFecha() + " | Cedula: " + a.getCedula_usuario() + " | Ruta: " + a.getCodigo_ruta() + " | Hora: " + a.getHora_abordaje() + " | Estado: " + a.getEstado());
        }

        System.out.println("\n================ CONTRATOS Y PAGOS ================");
        for (Contrato_pago c : contratos) {
            System.out.println(c.getNumero_contrato() + " | Cedula: " + c.getCedula_usuario() + " | Monto: " + c.getMonto_mensual() + " | Fecha: " + c.getFecha_pago() + " | Estado: " + c.getEstado_pago());
        }
    }
}
