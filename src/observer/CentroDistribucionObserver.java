
package observer;


public class CentroDistribucionObserver implements Observer {

    public void actualizar(String evento, Object entidad) {
        System.out.println("[CentroDistribución] Recibido evento: " + evento + " - " + entidad);
    }
}
