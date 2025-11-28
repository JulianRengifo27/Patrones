
package observer;

public class AuditoriaObserver implements Observer {

    public void actualizar(String evento, Object entidad) {
        System.out.println("[Auditoria] Evento: " + evento + " - " + entidad);
    }
}
