
package observer;


public class FacturacionObserver implements Observer {

    @Override
    public void actualizar(String evento, Object entidad) {
        System.out.println("[Facturacion] Actualizando por: " + evento);
    }
}
