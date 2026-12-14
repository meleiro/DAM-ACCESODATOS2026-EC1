package dao.orm;
import modelo.orm.SocioEntidad;
import conexion.JpaUtil;
import jakarta.persistence.*;
import java.util.List;
public class SocioDAOOrm {
    public List<SocioEntidad> listar() {
        // TODO: JPQL ordenado por id.
        throw new UnsupportedOperationException("Socio.listar");
    }
    public SocioEntidad buscar(int id) {
        // TODO: buscar por clave primaria.
        throw new UnsupportedOperationException("Socio.buscar");
    }
    public void insertar(SocioEntidad nuevo) {
        // TODO: persistir con ID generado.
        throw new UnsupportedOperationException("Socio.insertar");
    }
    public boolean actualizar(SocioEntidad actualizado) {
        // TODO: buscar entidad gestionada y actualizar campos; false si no existe.
        throw new UnsupportedOperationException("Socio.actualizar");
    }
    public boolean eliminar(int id) {
        // TODO: eliminar entidad gestionada; false si no existe.
        throw new UnsupportedOperationException("Socio.eliminar");
    }
    public List<SocioEntidad> filtrar(String texto) {
        // TODO: JPQL parametrizado: nombre contiene texto sin distinguir mayúsculas.
        throw new UnsupportedOperationException("Socio.filtrar");
    }
}
