package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Encomienda;

public class EncomiendaDAODerby implements EncomiendaDAO {

    private static final String SQL_INSERT =
        "INSERT INTO APP.ENCOMIENDA (ID, PESO, ESTADO) VALUES (?, ?, ?)";

    private static final String SQL_SELECT_ALL =
        "SELECT ID, PESO, ESTADO FROM APP.ENCOMIENDA";

    @Override
    public void guardar(Encomienda e) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = ConexionDerby.conectar();
            ps = con.prepareStatement(SQL_INSERT);
            ps.setInt(1, e.getId());
            ps.setDouble(2, e.getPeso());
            ps.setString(3, e.getEstado());
            ps.executeUpdate();
            System.out.println("Encomienda guardada en Derby: " + e);
        } catch (Exception ex) {
            System.out.println("Error guardando encomienda: " + ex.getMessage());
        } finally {
            ConexionDerby.cerrarAuto(ps);
            ConexionDerby.cerrarAuto(con);
        }
    }

    @Override
    public List<Encomienda> listarTodos() {
        List<Encomienda> lista = new ArrayList<Encomienda>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = ConexionDerby.conectar();
            ps = con.prepareStatement(SQL_SELECT_ALL);
            rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("ID");
                double peso = rs.getDouble("PESO");
                String estado = rs.getString("ESTADO");
                Encomienda e = new Encomienda(id, peso);
                // si tienes setEstado, puedes ponerlo aqui
                lista.add(e);
            }
        } catch (Exception ex) {
            System.out.println("Error listando encomiendas: " + ex.getMessage());
        } finally {
            ConexionDerby.cerrarAuto(rs);
            ConexionDerby.cerrarAuto(ps);
            ConexionDerby.cerrarAuto(con);
        }
        return lista;
    }
}