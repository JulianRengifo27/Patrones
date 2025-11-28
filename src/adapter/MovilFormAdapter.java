package adapter;

import model.SolicitudRecoleccion;

public class MovilFormAdapter implements FormularioEntrada {

    @Override
    public SolicitudRecoleccion crearSolicitud(int id) {
        System.out.println("Creando solicitud desde App Movil");
        return new SolicitudRecoleccion(id);
    }
}
