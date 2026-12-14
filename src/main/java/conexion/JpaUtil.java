package conexion;
import jakarta.persistence.*;
import java.util.Map;
public final class JpaUtil {
    private static EntityManagerFactory factoria;
    private JpaUtil() {}
    public static synchronized EntityManager abrir() {
        // TODO 2: leer LIBRERIA_DB_PASSWORD, validar, crear o reutilizar la factoría libreriaPU.
        // Devolver un EntityManager nuevo en cada llamada.
        throw new UnsupportedOperationException("TODO 2: abrir");
    }
    public static synchronized void cerrar() {
        // TODO 2: cerrar la factoría si está abierta y dejarla a null.
    }
}
