
package dao;

import conexion.ConexionBD;
import modelo.Afiliado;
import java.sql.*;

public class AfiliadoDAO {

public boolean guardarAfiliado(Afiliado afiliado) {
    
    String sql = "INSERT INTO afiliados(id_cliente,plan,fecha_afiliacion,estado) VALUES (?,?,?,?)";
    
    try {
        Connection con = ConexionBD.conectar();
        
        PreparedStatement ps = con.prepareStatement(sql);
        
        ps.setInt(1, afiliado.getIdCliente());
        ps.setString(2, afiliado.getPlan());
        ps.setString(3, afiliado.getFechaAfiliacion());
        ps.setString(4, afiliado.getEstado());
        
        ps.executeUpdate();
        
        return true;
    } catch (Exception e) {
        
        System.out.println(e.getMessage());
        
        return false;
    }
    
}
    
    public boolean actualizarAfiliado(Afiliado afiliado) {
        
        String sql = "UPDATE afiliados SET plan=?, estado=? WHERE id_afiliado=?";
        
        try {
            
            Connection con = ConexionBD.conectar();
            
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setString(1, afiliado.getPlan());
            ps.setString(2, afiliado.getEstado());
            ps.setInt(3, afiliado.getIdAfiliado());
            
            ps.executeUpdate();
            
            return true;
            
        } catch (Exception e) {
            
            return false;
        }
        
    }
    
    public boolean eliminarAfiliado(int id) {
        
        String sql = "DELETE FROM afiliados WHERE id_afiliado=?";
        
        try {
            Connection con = ConexionBD.conectar();
            
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setInt(1, id);
            
            ps.executeUpdate();
            
            return true;
        } catch (Exception e) {
        
            return false;
        }
        
    }
         
         
       
}
    
