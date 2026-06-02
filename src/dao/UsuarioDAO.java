
package dao;

import conexion.ConexionBD;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UsuarioDAO {
    
    public boolean guardarUsuario(Usuario usuario) {
        
        String sql = "INSERT INTO usuarios(nombre, correo, password, rol) VALUES (?, ?, ?, ?)";
        
        try {
            
            Connection con = ConexionBD.conectar();
            
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getPassword());
            ps.setString(4, usuario.getRol());
                                   
            ps.executeUpdate();
            
            System.out.println("Usuario guardado correctamente");
  
        return true;
        
    } catch (Exception e) {
    
    System.out.println("Error: " + e.getMessage());
    
    return false;
}
    
}
}