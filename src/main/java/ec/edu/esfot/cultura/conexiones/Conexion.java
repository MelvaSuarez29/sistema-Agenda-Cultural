package ec.edu.esfot.cultura.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public static Connection obtener() throws SQLException {
        String url = System.getenv().getOrDefault("MYSQL_URL",
                "jdbc:mysql://localhost:3306/repaso_cultura");
        String usuario = System.getenv("MYSQL_USER");
        String clave = System.getenv().getOrDefault("MYSQL_PASSWORD", "");
        if (usuario == null || usuario.isBlank()) {
            throw new SQLException("Configure MYSQL_USER en el entorno.");
        }
        return DriverManager.getConnection(url, usuario, clave);
    }

    public static void main(String[] args) {
        System.out.println("Conectado com sucesso!");
    }

}
