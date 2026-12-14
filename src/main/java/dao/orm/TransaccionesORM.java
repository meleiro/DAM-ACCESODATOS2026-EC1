package dao.orm;
import conexion.JpaUtil;
import jakarta.persistence.*;
import java.util.function.Function;
public final class TransaccionesORM {
    private TransaccionesORM() {}
    public static <T> T ejecutar(Function<EntityManager,T> accion) {
        // TODO 3: abrir EM, iniciar transacción, ejecutar acción, commit.
        // Ante RuntimeException, rollback si está activa y propagar el error.
        throw new UnsupportedOperationException("TODO 3: transacción");
    }
}
