
package decorator;


public class ObservacionDecorator implements EncomiendaInfo {

    private final EncomiendaInfo inner;

    public ObservacionDecorator(EncomiendaInfo inner) {
        this.inner = inner;
    }

    @Override
    public String getDescripcion() {
        return inner.getDescripcion() + " + Observacion";
    }
}
