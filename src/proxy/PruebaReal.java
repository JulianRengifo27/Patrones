
package proxy;


public class PruebaReal implements PruebaEntrega {

    @Override
    public void registrar(String detalle) {
        System.out.println("Registro real de prueba de entrega: " + detalle);
    }
}
