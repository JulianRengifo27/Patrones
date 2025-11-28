
package dao;

import java.util.List;

import model.Remitente;

public interface RemitenteDAO {
    
    void guardar(Remitente r);
    List<Remitente> listarTodos();
}
