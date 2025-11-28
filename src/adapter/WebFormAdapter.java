package adapter;

import model.SolicitudRecoleccion;

public class WebFormAdapter implements FormularioEntrada {

    @Override
    public SolicitudRecoleccion crearSolicitud(int id) {
        System.out.println("Creando solicitud desde WebForm");
        return new SolicitudRecoleccion(id);
    }
}
