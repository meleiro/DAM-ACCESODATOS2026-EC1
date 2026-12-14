package dao.orm;
import modelo.orm.LibroEntidad;
import conexion.JpaUtil;
import jakarta.persistence.*;
import java.util.List;
public class LibroDAOOrm {
    public List<LibroEntidad> listar() {
        // TODO: JPQL ordenado por id.
        throw new UnsupportedOperationException("Libro.listar");
    }
    public LibroEntidad buscar(int id) {
        // TODO: buscar por clave primaria.
        throw new UnsupportedOperationException("Libro.buscar");
    }
    public void insertar(LibroEntidad nuevo) {
        // TODO: persistir con ID generado.
        throw new UnsupportedOperationException("Libro.insertar");
    }
    public boolean actualizar(LibroEntidad actualizado) {
        // TODO: buscar entidad gestionada y actualizar campos; false si no existe.
        throw new UnsupportedOperationException("Libro.actualizar");
    }
    public boolean eliminar(int id) {
        // TODO: eliminar entidad gestionada; false si no existe.
        throw new UnsupportedOperationException("Libro.eliminar");
    }
    public List<LibroEntidad> filtrar(int limite) {
        // TODO: JPQL parametrizado: stock estrictamente inferior al límite.
        throw new UnsupportedOperationException("Libro.filtrar");
    }
    public void traspasarStock(int origen, int destino, int cantidad) {
        // TODO: una sola transacción: validar IDs distintos, cantidad positiva, existencia y stock suficiente; restar y sumar.
        throw new UnsupportedOperationException("Libro.traspasarStock");
    }
}
