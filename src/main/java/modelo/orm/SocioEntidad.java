package modelo.orm;
import java.math.BigDecimal;
import jakarta.persistence.*;
// TODO 1: mapear clase, tabla, identificador IDENTITY y columnas.
public class SocioEntidad {
    private Integer id;
    private String nombre;
    private String email;
    private boolean activo;
    public SocioEntidad() {}
    public SocioEntidad(Integer id, String nombre, String email, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.activo = activo;
    }
    public Integer getId() { return id; }
    public void setId(Integer valor) { this.id = valor; }
    public String getNombre() { return nombre; }
    public void setNombre(String valor) { this.nombre = valor; }
    public String getEmail() { return email; }
    public void setEmail(String valor) { this.email = valor; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean valor) { this.activo = valor; }
}
