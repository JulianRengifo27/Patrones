
package observer;


public class StatsObserver implements Observer {

    @Override
    public void actualizar(String evento, Object entidad) {
        System.out.println("[Estadisticas] Actualizando stats por: " + evento);
    }
}
