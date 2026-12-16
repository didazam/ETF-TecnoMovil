package dao;

import database.DatabaseConection;
import model.Sucursal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SucursalDao {
    public List<Sucursal> lista() throws SQLException {
        List<Sucursal> sucursales = new ArrayList<>();
        String sql = "SELECT * FROM sucursal";
        try (Connection con = DatabaseConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){

            while (rs.next()) {
                String codigo = rs.getString("codigo");
                String nombre = rs.getString("nombre");
                String ciudad = rs.getString("ciudad");
                String telefono = rs.getString("telefono");

                sucursales.add(new Sucursal(codigo, nombre, ciudad, telefono));
            }

            return sucursales;
        }
    }
    public Sucursal buscarPorCodigo(String codigo) throws SQLException {
        String sql = "SELECT * FROM sucursal WHERE codigo = ?";
        try (Connection con = DatabaseConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Sucursal(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getString("ciudad"),
                            rs.getString("telefono")
                    );
                }
            }
        }
        return null;
    }
    public boolean insertar(Sucursal s) throws SQLException {
        String sql = "INSERT INTO sucursal (codigo, nombre, ciudad, telefono) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getCodigo());
            ps.setString(2, s.getNombre());
            ps.setString(3, s.getCiudad());
            ps.setString(4, s.getTelefono());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }
    }
    public boolean actualizar(Sucursal s) throws SQLException {
        String sql = "UPDATE sucursal SET nombre = ?, ciudad = ?, telefono = ? WHERE codigo = ?";
        try (Connection con = DatabaseConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getNombre());
            ps.setString(2, s.getCiudad());
            ps.setString(3, s.getTelefono());
            ps.setString(4, s.getCodigo());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }
    }
    public boolean eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM sucursal WHERE codigo = ?";
        try (Connection con = DatabaseConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, codigo);

                int rowsAffected = ps.executeUpdate();
                return rowsAffected > 0;
            }
        }
}

