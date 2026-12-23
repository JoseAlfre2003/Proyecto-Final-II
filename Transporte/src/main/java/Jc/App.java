package Jc;

import Jc.aplicacion.TransporteRepositorioFactory;
import Jc.aplicacion.TransporteSalidaFactory;
import Jc.dominio.*;
import Jc.infraestructura.UsuarioRepositorio;
import Jc.presentacion.TransporteSalida;
import Jc.presentacion.TransporteVentana;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuracion config = new Configuracion("config.json");
        TransporteRepositorioFactory repoFactory = new TransporteRepositorioFactory(config);

        // Guardamos el repositorio de usuarios en una variable (sea DB, TXT o JSON según config.json)
        UsuarioRepositorio usuarioRepo = repoFactory.crearUsuarioRepositorio();

        List<Usuarios> usuarios = usuarioRepo.getAll();
        List<Institucion> instituciones = repoFactory.crearInstitucionRepositorio().getAll();
        List<Ruta> rutas = repoFactory.crearRutaRepositorio().getAll();
        List<Asistencia> asistencias = repoFactory.crearAsistenciaRepositorio().getAll();
        List<Contrato_pago> contratos = repoFactory.crearContratoPagoRepositorio().getAll();

        TransporteSalidaFactory salidaFactory = new TransporteSalidaFactory(config);
        TransporteSalida salida = salidaFactory.crearSalida();

        // Si la salida es la ventana gráfica, le conectamos el repositorio para que pueda guardar
        if (salida instanceof TransporteVentana) {
            ((TransporteVentana) salida).setUsuarioRepositorio(usuarioRepo);
        }

        salida.mostrar(usuarios, instituciones, rutas, asistencias, contratos);
    }
}
