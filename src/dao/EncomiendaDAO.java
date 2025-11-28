package dao;

import java.util.List;
import model.Encomienda;

public interface EncomiendaDAO {

    void guardar(Encomienda e);

    List<Encomienda> listarTodos();
}
