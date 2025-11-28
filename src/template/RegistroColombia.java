
package template;

import dao.RemitenteDAO;
import model.Remitente;


public class RegistroColombia extends RegistroRemitenteTemplate {

    public RegistroColombia(Remitente r, RemitenteDAO dao) {
        super(r, dao);
    }

    @Override
    protected void validarDocumento() {
        System.out.println("Validando cedula colombiana para " + remitente);
    }
}
