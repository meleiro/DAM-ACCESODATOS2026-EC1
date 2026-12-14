package modelo.orm;
import java.math.BigDecimal;
import jakarta.persistence.*;
// TODO 1: mapear clase, tabla, identificador IDENTITY y columnas.
public class LibroEntidad {
    private Integer id;
    private String titulo;
    private String autor;
    private BigDecimal precio;
    private int stock;
    public LibroEntidad() {}
    public LibroEntidad(Integer id, String titulo, String autor, BigDecimal precio, int stock) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.stock = stock;
    }
    public Integer getId() { return id; }
    public void setId(Integer valor) { this.id = valor; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String valor) { this.titulo = valor; }
    public String getAutor() { return autor; }
    public void setAutor(String valor) { this.autor = valor; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal valor) { this.precio = valor; }
    public int getStock() { return stock; }
    public void setStock(int valor) { this.stock = valor; }
}
