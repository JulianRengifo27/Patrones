
package model;

import observer.Subject;


public class Encomienda extends Subject {

    private int id;
    private double peso;
    private String estado;

    public Encomienda(int id, double peso) {
        this.id = id;
        this.peso = peso;
        this.estado = "Creada";
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("Encomienda " + id + " estado: " + estado);
        notificar("EncomiendaCambioEstado", this);
    }

    public int getId() {
        return id;
    }

    public double getPeso() {
        return peso;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return "Encomienda{id=" + id + ", peso=" + peso + ", estado=" + estado + "}";
    }
}
