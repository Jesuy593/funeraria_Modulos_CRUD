
package modelo;
      
public class Afiliado {
    
    private int idAfiliado;
    private int idCliente;
    private String plan;
    private String fechaAfiliacion;
    private String estado;
    
    public Afiliado() {
        
    }
    
    public Afiliado(int idAfiliado,
                    int idCliente,
                    String plan,
                    String fechaAfiliacion,
                    String estado) {
        
        this.idAfiliado = idAfiliado;
        this.idCliente = idCliente;
        this.plan = plan;
        this.fechaAfiliacion = fechaAfiliacion;
        this.estado = estado;
    }
    
    public int getIdAfiliado() {
        return idAfiliado;
    }
    
    public int getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getPlan() {
        return plan;
    }
    
    public void setPlan(String plan) {
        this.plan = plan;
    }
    
    public String getFechaAfiliacion() {
        return fechaAfiliacion;
    }
    
    public void setFechaAfiliacion(String fechaAfiliacion) {
        this.fechaAfiliacion = fechaAfiliacion;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
            
    
}
