
package decorator;


public class FotoDecorator implements EncomiendaInfo {

    private final EncomiendaInfo inner;

    public FotoDecorator(EncomiendaInfo inner) {
        this.inner = inner;
    }

    @Override
    public String getDescripcion() {
        return inner.getDescripcion() + " + Foto";
    }
}
