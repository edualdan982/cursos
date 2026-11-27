package edual.reactive;

// Si usas Java 17 o superior, un record es lo más limpio y Spring lo serializa a JSON automáticamente
public record UsuarioDTO(Long id, String nombre, String email) {
}
