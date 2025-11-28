
package model;

public class Recolector {

    private int id;
    private String nombre;

    public Recolector(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Recolector{id=" + id + ", nombre=" + nombre + "}";
    }
}
