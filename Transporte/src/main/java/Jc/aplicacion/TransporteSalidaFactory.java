package Jc.aplicacion;

import Jc.dominio.Configuracion;
import Jc.presentacion.TransporteConsola;
import Jc.presentacion.TransporteSalida;
import Jc.presentacion.TransporteVentana;

public class TransporteSalidaFactory {
    private Configuracion config;

    public TransporteSalidaFactory(Configuracion config) {
        this.config = config;
    }

    public TransporteSalida crearSalida() {
        if (config.getSalida().equalsIgnoreCase("ventana")) {
            return new TransporteVentana();
        }
        return new TransporteConsola();
    }
}
