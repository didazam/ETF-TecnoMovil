package dao;

import database.DatabaseConection;
import model.Dispositivo;
import model.Notebook;
import model.Tablet;
import model.Telefono;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DispositivoDao {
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

                if (tipo.equalsIgnoreCase("Tablet")) {
                    boolean incluyeLapiz = rs.getBoolean("incluye_lapiz");
                    String tipoPantalla = rs.getString("tipo_pantalla");
                    dispositivos.add(new Tablet(codigo, marca, modelo, pulgadaPantalla,
                            almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo,
                            incluyeLapiz, tipoPantalla));

                } else if (tipo.equalsIgnoreCase("Telefono")) {
                    int cantMpx = rs.getInt("cant_mpx");
                    String tipoCertificacion = rs.getString("tipo_certificacion");
                    dispositivos.add(new Telefono(codigo, marca, modelo, pulgadaPantalla,
                            almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo,
                            cantMpx, tipoCertificacion));

                } else if (tipo.equalsIgnoreCase("Notebook")) {
                    String tipoUso = rs.getString("tipo_uso");
                    boolean tecladoIlum = rs.getBoolean("teclado_ilum");
                    dispositivos.add(new Notebook(codigo, marca, modelo, pulgadaPantalla, almacenamiento, capacidadBateria, memoriaRam, estadoDispositivo, tipoUso, tecladoIlum));
                }
            }

            return dispositivos;
        }
    }
}
