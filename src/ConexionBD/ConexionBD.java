
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
    private static final String URL = "jdbc:mysql://localhost:3306/funeraria";
    
    private static final String USER = "root";
    
    private static final String PASSWORD = "BD2025Sena#*";
    
    public static Connection conectar() {
        
        Connection con = null;
        
        try {
            
            con = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
                            
            );
            
            System.out.println("Conexion Exitosa");
            
        } catch (SQLException e) {
        
        System.out.println(e.getMessage());
    }
        
        return con;
    }
    
}
