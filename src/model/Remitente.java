
package model;

import observer.Subject;


public class Remitente extends Subject {

    private int id;
    private String nombre;
    private String email;

    public Remitente(int id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }
    

    @Override
    public String toString() {
        return "Remitente{id=" + id + ", nombre=" + nombre + "}";
    }
}
