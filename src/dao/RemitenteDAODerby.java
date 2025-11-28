package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Remitente;

public class RemitenteDAODerby implements RemitenteDAO {

    private static final String SQL_INSERT =
        "INSERT INTO APP.REMITENTE (ID, NOMBRE, EMAIL) VALUES (?, ?, ?)";

    private static final String SQL_SELECT_ALL =
        "SELECT ID, NOMBRE, EMAIL FROM APP.REMITENTE";

    @Override
    public void guardar(Remitente r) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = ConexionDerby.conectar();
            ps = con.prepareStatement(SQL_INSERT);
            ps.setInt(1, r.getId());
            ps.setString(2, r.getNombre());
            ps.setString(3, r.getEmail());
            ps.executeUpdate();
            System.out.println("Remitente guardado en Derby: " + r);
        } catch (Exception ex) {
            System.out.println("Error guardando remitente: " + ex.getMessage());
        } finally {
            ConexionDerby.cerrarAuto(ps);
            ConexionDerby.cerrarAuto(con);
        }
    }

    @Override
    public List<Remitente> listarTodos() {
        List<Remitente> lista = new ArrayList<Remitente>();
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = ConexionDerby.conectar();
            ps = con.prepareStatement(SQL_SELECT_ALL);
            rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("ID");
                String nombre = rs.getString("NOMBRE");
                String email = rs.getString("EMAIL");
                Remitente r = new Remitente(id, nombre, email);
                lista.add(r);
            }
        } catch (Exception ex) {
            System.out.println("Error listando remitentes: " + ex.getMessage());
        } finally {
            ConexionDerby.cerrarAuto(rs);
            ConexionDerby.cerrarAuto(ps);
            ConexionDerby.cerrarAuto(con);
        }
        return lista;
    }
}
