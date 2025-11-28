
package singleton;

import dao.RecolectorDAO;
import dao.RecolectorDAODerby;
import model.Recolector;


public class Asignador {

    private static Asignador instance;
    private final RecolectorDAO recolectorDAO = new RecolectorDAODerby();

    private Asignador() {
    }

    public static Asignador getInstance() {
        if (instance == null) {
            instance = new Asignador();
        }
        return instance;
    }

    public Recolector asignar(int solicitudId) {
        System.out.println("Asignador: buscando recolector para solicitud " + solicitudId);
        java.util.List<Recolector> disponibles = recolectorDAO.listarDisponibles();
        Recolector escogido = disponibles.get(0);
        System.out.println("Asignador: asignado " + escogido);
        return escogido;
    }
}
