
package singleton;

import model.Recolector;
import model.SolicitudRecoleccion;
import observer.Subject;


public class AsignacionRecolector extends Subject {

    public void asignarA(SolicitudRecoleccion solicitud) {
        Recolector recolector = Asignador.getInstance().asignar(solicitud.hashCode());
        System.out.println("Asignación realizada: " + recolector);
        notificar("RecolectorAsignado", solicitud);
    }

}
