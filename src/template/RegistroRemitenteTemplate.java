
package template;

import dao.RemitenteDAO;
import model.Remitente;
import observer.Subject;


public abstract class RegistroRemitenteTemplate {

    protected Remitente remitente;
    protected RemitenteDAO dao;

    public RegistroRemitenteTemplate(Remitente r, RemitenteDAO dao) {
        this.remitente = r;
        this.dao = dao;
    }

    public final void registrar() {
        validarDocumento();
        validarEmail();
        guardar();
        afterSave();
    }

    protected abstract void validarDocumento();

    protected void validarEmail() {
        System.out.println("Validando formato de email (basico) para " + remitente);
    }

    protected void guardar() {
        dao.guardar(remitente);
    }

    protected void afterSave() {
        if (remitente instanceof Subject) {
            ((Subject) remitente).notificar("RemitenteRegistrado", remitente);
        }
    }
}
