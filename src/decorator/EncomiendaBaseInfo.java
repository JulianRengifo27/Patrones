
package decorator;

import model.Encomienda;


public class EncomiendaBaseInfo implements EncomiendaInfo {

    private final Encomienda encomienda;

    public EncomiendaBaseInfo(Encomienda e) {
        this.encomienda = e;
    }

    @Override
    public String getDescripcion() {
        return "Encomienda#" + encomienda.toString();
    }
}

