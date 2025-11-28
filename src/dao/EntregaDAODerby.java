package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Entrega;

public class EntregaDAODerby implements EntregaDAO {

    private static final String SQL_INSERT =
        "INSERT INTO APP.ENTREGA (ID, ESTADO) VALUES (?, ?)";

    private static final String SQL_SELECT_ALL =
        "SELECT ID, ESTADO FROM APP.ENTREGA";

    @Override
    public void guardar(Entrega en) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = ConexionDerby.conectar();
            ps = con.prepareStatement(SQL_INSERT);
            ps.setInt(1, en.getId());
            ps.setString(2, en.getEstado());
            ps.executeUpdate();
            System.out.println("Entrega guardada en Derby: " + en);
        } catch (Exception ex) {
            System.out.println("Error guardando entrega: " + ex.getMessage());
        } finally {
            ConexionDerby.cerrarAuto(ps);
            ConexionDerby.cerrarAuto(con);
        }
    }

    @Override
    public List<Entrega> listarTodos() {
        List<Entrega> lista = new ArrayList<Entrega>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = ConexionDerby.conectar();
            ps = con.prepareStatement(SQL_SELECT_ALL);
            rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("ID");
                String estado = rs.getString("ESTADO");
                Entrega en = new Entrega(id);
            
                lista.add(en);
            }
        } catch (Exception ex) {
            System.out.println("Error listando entregas: " + ex.getMessage());
        } finally {
            ConexionDerby.cerrarAuto(rs);
            ConexionDerby.cerrarAuto(ps);
            ConexionDerby.cerrarAuto(con);
        }
        return lista;
    }
}