package dao;

import java.util.List;
import model.Entrega;

public interface EntregaDAO {

    void guardar(Entrega en);

    List<Entrega> listarTodos();
}
