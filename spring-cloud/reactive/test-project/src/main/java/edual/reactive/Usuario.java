package edual.reactive;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Table;

@Table("USUARIOS") // En mayúsculas para coincidir con H2 por defecto
public record Usuario(
        @Id Long id,
        String nombre,
        String email,
        String passwordSecreta,
        @Transient boolean nuevo
) implements Persistable<Long> {

    public Usuario(Long id, String nombre, String email, String passwordSecreta) {
        this(id, nombre, email, passwordSecreta, true);
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        return nuevo || id == null;
    }
}