
package observer;


public class NotificacionObserver implements Observer {

    @Override
    public void actualizar(String evento, Object entidad) {
        System.out.println("[Notificacion] Enviando notificacion por: " + evento + " - " + entidad);
    }
}
