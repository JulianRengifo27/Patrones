
package template;

import model.Encomienda;


public class ClasificacionPorPeso extends ProcesoClasificacion {

    @Override
    protected void determinarCategoria(Encomienda e) {
        System.out.println("Determinando categoria por peso");
    }

    @Override
    protected void asignarCentro(Encomienda e) {
        System.out.println("Asignando centro por peso");
    }
}
