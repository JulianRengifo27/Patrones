
package model;

import observer.Subject;


public class Entrega extends Subject {

    private int id;
    private String estado;

    public Entrega(int id) {
        this.id = id;
        this.estado = "Pendiente";
    }

    public void confirmarEntrega() {
        this.estado = "Entregado";
        System.out.println("Entrega " + id + " confirmada.");
        notificar("EntregaConfirmada", this);
    }

    public int getId() {
        return id;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return "Entrega{id=" + id + ", estado=" + estado + "}";
    }
}
