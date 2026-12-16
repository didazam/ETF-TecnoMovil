package dao;

import database.DatabaseConection;
import model.Dispositivo;
import model.Notebook;
import model.Tablet;
import model.Telefono;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Sucursal;
public class DispositivoDao {
    private final SucursalDao sucursalDao = new SucursalDao();
    public List<Dispositivo> listarTodos() throws SQLException {
        List<Dispositivo> dispositivos = new ArrayList<>();
        String sql = "SELECT * FROM dispositivo";
        try (Connection con = DatabaseConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){


            while (rs.next()) {
                String codigo = rs.getString("codigo");
                String tipo = rs.getString("tipo");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                double pulgadaPantalla = rs.getDouble("pulgada_pantalla");
                int capacidadBateria = rs.getInt("capacidad_bateria");
                int almacenamiento = rs.getInt("almacenamiento");
                int memoriaRam = rs.getInt("memoria_ram");
                String estadoDispositivo = rs.getString("estado_dispositivo");
                String codigoSucursal = rs.getString("codigo_sucursal");
                Sucursal sucursal = sucursalDao.buscarPorCodigo(codigoSucursal);
                if (tipo.equalsIgnoreCase("Tablet")) {
                    boolean incluyeLapiz = rs.getBoolean("incluye_lapiz");
                    String tipoPantalla = rs.getString("tipo_pantalla");
                    dispositivos.add(new Tablet(codigo, marca, modelo, pulgadaPantalla,
                            almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo,sucursal,
                            incluyeLapiz, tipoPantalla));

                } else if (tipo.equalsIgnoreCase("Telefono")) {
                    int cantMpx = rs.getInt("cant_mpx");
                    String tipoCertificacion = rs.getString("tipo_certificacion");
                    dispositivos.add(new Telefono(codigo, marca, modelo, pulgadaPantalla,
                            almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo,sucursal,
                            cantMpx, tipoCertificacion));

                } else if (tipo.equalsIgnoreCase("Notebook")) {
                    String tipoUso = rs.getString("tipo_uso");
                    boolean tecladoIlum = rs.getBoolean("teclado_ilum");
                    dispositivos.add(new Notebook(codigo, marca, modelo, pulgadaPantalla, almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo,sucursal, tipoUso, tecladoIlum));
                }
            }

            return dispositivos;
        }
    }
    public boolean insertar(Dispositivo d) throws SQLException {
        String sql = "INSERT INTO dispositivo (codigo, tipo, marca, modelo, pulgada_pantalla, "
                + "capacidad_bateria, almacenamiento, memoria_ram, estado_dispositivo,codigo_sucursal, "
                + "incluye_lapiz, tipo_pantalla, tipo_certificacion, cant_mpx, tipo_uso, teclado_ilum) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";

        try (Connection con = DatabaseConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getCodigo());
            ps.setString(2, d.getTipo());
            ps.setString(3, d.getMarca());
            ps.setString(4, d.getModelo());
            ps.setDouble(5, d.getPulgadaPantalla());
            ps.setInt(6, d.getCapacidadBateria());
            ps.setInt(7, d.getAlmacenamiento());
            ps.setInt(8, d.getMemoriaRam());
            ps.setString(9, d.getEstadoDispositivo());
            ps.setString(10, d.getSucursal().getCodigo());
            if (d instanceof Tablet tablet) {
                ps.setBoolean(11, tablet.getIncluyeLapiz());
                ps.setString(12, tablet.getTipoPantalla());
                ps.setNull(13, Types.VARCHAR);
                ps.setNull(14, Types.INTEGER);
                ps.setNull(15, Types.VARCHAR);
                ps.setNull(16, Types.BOOLEAN);
            } else if (d instanceof Telefono telefono) {
                ps.setNull(11, Types.BOOLEAN);
                ps.setNull(12, Types.VARCHAR);
                ps.setString(13, telefono.getTipoCertificacion());
                ps.setInt(14, telefono.getCantMpx());
                ps.setNull(15, Types.VARCHAR);
                ps.setNull(16, Types.BOOLEAN);
            } else if (d instanceof Notebook notebook) {
                ps.setNull(11, Types.BOOLEAN);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.VARCHAR);
                ps.setNull(14, Types.INTEGER);
                ps.setString(15, notebook.getTipoUso());
                ps.setBoolean(16, notebook.isTecladoIlum());
            }

            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }

    public boolean actualizar(Dispositivo d) throws SQLException {
        String sql = "UPDATE dispositivo SET tipo = ?, marca = ?, modelo = ?, pulgada_pantalla = ?, "
                + "capacidad_bateria = ?, almacenamiento = ?, memoria_ram = ?, estado_dispositivo = ?,codigo_sucursal = ?, "
                + "incluye_lapiz = ?, tipo_pantalla = ?, tipo_certificacion = ?, cant_mpx = ?, "
                + "tipo_uso = ?, teclado_ilum = ? WHERE codigo = ?";

        try (Connection con = DatabaseConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getTipo());
            ps.setString(2, d.getMarca());
            ps.setString(3, d.getModelo());
            ps.setDouble(4, d.getPulgadaPantalla());
            ps.setInt(5, d.getCapacidadBateria());
            ps.setInt(6, d.getAlmacenamiento());
            ps.setInt(7, d.getMemoriaRam());
            ps.setString(8, d.getEstadoDispositivo());
            ps.setString(9, d.getSucursal().getCodigo());
            if (d instanceof Tablet tablet) {
                ps.setBoolean(10, tablet.getIncluyeLapiz());
                ps.setString(11, tablet.getTipoPantalla());
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.BOOLEAN);
            } else if (d instanceof Telefono telefono) {
                ps.setNull(10, Types.BOOLEAN);
                ps.setNull(11, Types.VARCHAR);
                ps.setString(12, telefono.getTipoCertificacion());
                ps.setInt(13, telefono.getCantMpx());
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.BOOLEAN);
            } else if (d instanceof Notebook notebook) {
                ps.setNull(10, Types.BOOLEAN);
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.INTEGER);
                ps.setString(14, notebook.getTipoUso());
                ps.setBoolean(15, notebook.isTecladoIlum());
            }
            ps.setString(16, d.getCodigo());
            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }

    public boolean eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM dispositivo WHERE codigo = ?";
        try (Connection con = DatabaseConection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }
}
