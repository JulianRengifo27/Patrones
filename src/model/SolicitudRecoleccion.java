
package model;

import observer.Subject;


public class SolicitudRecoleccion extends Subject {

    private int id;
    private String estado;

    public SolicitudRecoleccion(int id) {
        this.id = id;
        this.estado = "Pendiente";
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("Solicitud " + id + " ahora: " + estado);
        notificar("SolicitudCambioEstado", this);
    }

    @Override
    public String toString() {
        return "SolicitudRecoleccion{id=" + id + ", estado=" + estado + "}";
    }

    public int getId() {
        return id;
    }

    public String getEstado() {
        return estado;
    }

}
