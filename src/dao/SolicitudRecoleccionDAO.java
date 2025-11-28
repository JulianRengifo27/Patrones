package dao;

import java.util.List;
import model.SolicitudRecoleccion;

public interface SolicitudRecoleccionDAO {

    void guardar(SolicitudRecoleccion s);

    List<SolicitudRecoleccion> listarTodos();
}
