package edual.reactive;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("usuarios")
public record Usuario(@Id Long id, String nombre, String email) {
    
}
