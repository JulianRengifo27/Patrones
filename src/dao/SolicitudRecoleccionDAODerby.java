package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.SolicitudRecoleccion;

public class SolicitudRecoleccionDAODerby implements SolicitudRecoleccionDAO {

    private static final String SQL_INSERT =
        "INSERT INTO APP.SOLICITUD_RECOLECCION (ID, ESTADO) VALUES (?, ?)";

    private static final String SQL_SELECT_ALL =
        "SELECT ID, ESTADO FROM APP.SOLICITUD_RECOLECCION";

    @Override
    public void guardar(SolicitudRecoleccion s) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = ConexionDerby.conectar();
            ps = con.prepareStatement(SQL_INSERT);
            ps.setInt(1, s.getId());
            ps.setString(2, s.getEstado());
            ps.executeUpdate();
            System.out.println("Solicitud guardada en Derby: " + s);
        } catch (Exception ex) {
            System.out.println("Error guardando solicitud: " + ex.getMessage());
        } finally {
            ConexionDerby.cerrarAuto(ps);
            ConexionDerby.cerrarAuto(con);
        }
    }

    @Override
    public List<SolicitudRecoleccion> listarTodos() {
        List<SolicitudRecoleccion> lista = new ArrayList<SolicitudRecoleccion>();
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
                SolicitudRecoleccion s = new SolicitudRecoleccion(id);
             
                lista.add(s);
            }
        } catch (Exception ex) {
            System.out.println("Error listando solicitudes: " + ex.getMessage());
        } finally {
            ConexionDerby.cerrarAuto(rs);
            ConexionDerby.cerrarAuto(ps);
            ConexionDerby.cerrarAuto(con);
        }
        return lista;
    }
}