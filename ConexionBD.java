package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {
    // Crea automáticamente el archivo cafeteria.db en la raíz del proyecto
    private static final String URL = "jdbc:sqlite:cafeteria.dbc";

    public static String probarConexion() {
        StringBuilder mensaje = new StringBuilder();

        // Uso de try-with-resources para garantizar el cierre automático de recursos
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {

            // Simulación de creación de tabla y consulta simple
            stmt.execute("CREATE TABLE IF NOT EXISTS pedidos (id INTEGER PRIMARY KEY AUTOINCREMENT, monto REAL)");
            
            try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM pedidos")) {
                if (rs.next()) {
                    mensaje.append("[BD OK] Conexión exitosa a SQLite.\n");
                    mensaje.append("Registros actuales en tabla 'pedidos': ").append(rs.getInt("total")).append("\n");
                }
            }

        } catch (SQLException e) {
            mensaje.append("[BD ERROR] No se pudo conectar a la base de datos.\n");
            mensaje.append("Detalle: ").append(e.getMessage()).append("\n");
        }

        return mensaje.toString();
    }
}