
package template;

import dao.RemitenteDAO;
import model.Remitente;


public class RegistroExtranjero extends RegistroRemitenteTemplate {

    public RegistroExtranjero(Remitente r, RemitenteDAO dao) {
        super(r, dao);
    }

    @Override
    protected void validarDocumento() {
        System.out.println("Validando pasaporte para " + remitente);
    }
}
