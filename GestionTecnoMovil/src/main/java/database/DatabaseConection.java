package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConection {
    private static final String URL = "jdbc:mysql://localhost:3306/tecnomovil_et";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }
    public static void main(String[] args) {
        try (Connection con = DatabaseConection.getConnection()) {
            System.out.println("Conexión exitosa a MySQL");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
