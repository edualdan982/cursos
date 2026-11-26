package edual.reactive;

import java.util.Map;

import org.springframework.stereotype.Service;

import reactor.core.publisher.Mono;

// 1. Entidad interna
record Usuario(Long id, String nombre, String email, String passwordSecreta) {
}

// 2. DTO de salida (oculta la password)
record UsuarioDTO(String nombre, String email) {
}

// 3. Servicio simulando una consulta reactiva
@Service
class UsuarioService {

    // Base de datos simulada en memoria
    private final Map<Long, Usuario> baseDeDatos = Map.of(
            1L, new Usuario(1L, "Ana", "ana@mail.com", "123456"),
            2L, new Usuario(2L, "Carlos", "carlos@mail.com", "abcdef"));

    public Mono<UsuarioDTO> obtenerPerfil(Long id) {
        // Mono.justOrEmpty crea un Mono con el usuario si existe, o un Mono.empty() si
        // es null
        return Mono.justOrEmpty(baseDeDatos.get(id))
                .map(usuario -> new UsuarioDTO(usuario.nombre(), usuario.email()))
                .switchIfEmpty(Mono.error(new RuntimeException("Usuario no encontrado")));
    }
}
