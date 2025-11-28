
package template;

import model.Encomienda;


public abstract class ProcesoClasificacion {

    public final void procesar(Encomienda e) {
        validarDatos(e);
        determinarCategoria(e);
        asignarCentro(e);
        e.cambiarEstado("Clasificada");
    }

    protected void validarDatos(Encomienda e) {
        System.out.println("Validando datos de encomienda: " + e);
    }

    protected abstract void determinarCategoria(Encomienda e);

    protected abstract void asignarCentro(Encomienda e);
}
