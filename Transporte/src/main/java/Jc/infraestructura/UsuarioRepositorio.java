package Jc.infraestructura;

import Jc.dominio.Usuarios;
import java.util.List;

public interface UsuarioRepositorio {
    public List<Usuarios> getAll();
    public boolean grabar(Usuarios u);
}

