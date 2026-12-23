package Jc.aplicacion;

import Jc.dominio.Configuracion;
import Jc.infraestructura.*;

public class TransporteRepositorioFactory {
    private Configuracion config;

    public TransporteRepositorioFactory(Configuracion config) {
        this.config = config;
    }

    public UsuarioRepositorio crearUsuarioRepositorio() {
        if (config.getRepositorio().equalsIgnoreCase("json")) {
            return new UsuarioRepositorioJSON(config.getArchivoUsuarios());
        } else if (config.getRepositorio().equalsIgnoreCase("txt")) {
            return new UsuarioRepositorioTXT(config.getArchivoUsuarios());
        } else if (config.getRepositorio().equalsIgnoreCase("db")) {
            return new UsuarioRepositorioDB(config);
        }
        throw new RuntimeException("Tipo de repositorio no soportado: " + config.getRepositorio());
    }

    public InstitucionRepositorio crearInstitucionRepositorio() {
        if (config.getRepositorio().equalsIgnoreCase("json")) {
            return new InstitucionRepositorioJSON(config.getArchivoInstituciones());
        } else if (config.getRepositorio().equalsIgnoreCase("txt")) {
            return new InstitucionRepositorioTXT(config.getArchivoInstituciones());
        } else if (config.getRepositorio().equalsIgnoreCase("db")) {
            return new InstitucionRepositorioDB(config);
        }
        throw new RuntimeException("Tipo de repositorio no soportado: " + config.getRepositorio());
    }

    public RutaRepositorio crearRutaRepositorio() {
        if (config.getRepositorio().equalsIgnoreCase("json")) {
            return new RutaRepositorioJSON(config.getArchivoRutas());
        } else if (config.getRepositorio().equalsIgnoreCase("txt")) {
            return new RutaRepositorioTXT(config.getArchivoRutas());
        } else if (config.getRepositorio().equalsIgnoreCase("db")) {
            return new RutaRepositorioDB(config);
        }
        throw new RuntimeException("Tipo de repositorio no soportado: " + config.getRepositorio());
    }

    public AsistenciaRepositorio crearAsistenciaRepositorio() {
        if (config.getRepositorio().equalsIgnoreCase("json")) {
            return new AsistenciaRepositorioJSON(config.getArchivoAsistencia());
        } else if (config.getRepositorio().equalsIgnoreCase("txt")) {
            return new AsistenciaRepositorioTXT(config.getArchivoAsistencia());
        } else if (config.getRepositorio().equalsIgnoreCase("db")) {
            return new AsistenciaRepositorioDB(config);
        }
        throw new RuntimeException("Tipo de repositorio no soportado: " + config.getRepositorio());
    }

    public ContratoPagoRepositorio crearContratoPagoRepositorio() {
        if (config.getRepositorio().equalsIgnoreCase("json")) {
            return new ContratoPagoRepositorioJSON(config.getArchivoContratoPago());
        } else if (config.getRepositorio().equalsIgnoreCase("txt")) {
            return new ContratoPagoRepositorioTXT(config.getArchivoContratoPago());
        } else if (config.getRepositorio().equalsIgnoreCase("db")) {
            return new ContratoPagoRepositorioDB(config);
        }
        throw new RuntimeException("Tipo de repositorio no soportado: " + config.getRepositorio());
    }
}
