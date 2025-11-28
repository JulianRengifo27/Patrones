
package proxy;


public class PruebaProxy implements PruebaEntrega {

    private PruebaReal real = new PruebaReal();

    @Override
    public void registrar(String detalle) {

        System.out.println("Proxy: verificando validez de la prueba...");
        real.registrar(detalle);
    }
}
