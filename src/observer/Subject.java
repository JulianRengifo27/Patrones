
package observer;


import java.util.ArrayList;

public class Subject {
    private ArrayList<Observer> observers = new ArrayList<Observer>();

    public void agregarObserver(Observer o) {
        if (!observers.contains(o)) observers.add(o);
    }

    public void removerObserver(Observer o) {
        observers.remove(o);
    }

    public void notificar(String evento, Object entidad) {
        for (Observer o : observers) {
            o.actualizar(evento, entidad);
        }
    }
}

