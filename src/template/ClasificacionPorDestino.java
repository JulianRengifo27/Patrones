
package template;

import model.Encomienda;


public class ClasificacionPorDestino extends ProcesoClasificacion {

    @Override
    protected void determinarCategoria(Encomienda e) {
        System.out.println("Determinando categoria por destino");
    }

    @Override
    protected void asignarCentro(Encomienda e) {
        System.out.println("Asignando centro por ciudad destino");
    }
}
