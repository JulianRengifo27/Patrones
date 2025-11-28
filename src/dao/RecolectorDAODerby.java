package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Recolector;

public class RecolectorDAODerby implements RecolectorDAO {

    private static final String SQL_SELECT = "SELECT id, nombre FROM APP.recolector";

    @Override
    public List<Recolector> listarDisponibles() {
        List<Recolector> lista = new ArrayList<>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = ConexionDerby.conectar();
            ps = con.prepareStatement(SQL_SELECT);
            rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                lista.add(new Recolector(id, nombre));
            }
            System.out.println("Recolectores consultados en Derby");
        } catch (Exception ex) {
            System.out.println("Error listando recolectores: " + ex.getMessage());
        } finally {
            ConexionDerby.cerrarAuto(rs);
            ConexionDerby.cerrarAuto(ps);
            ConexionDerby.cerrarAuto(con);
        }
        return lista;
    }
}
