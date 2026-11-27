package edual.reactive;

import java.util.Map;

import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

// 3. Servicio simulando una consulta reactiva
@Service
class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final R2dbcEntityTemplate template;

    public UsuarioService(UsuarioRepository usuarioRepository, R2dbcEntityTemplate template) {
        this.usuarioRepository = usuarioRepository;
        this.template = template;
    }

    // Base de datos simulada en memoria
    private final Map<Long, Usuario> baseDeDatos = Map.of(
            1L, new Usuario(1L, "Ana", "ana@mail.com", "123456"),
            2L, new Usuario(2L, "Carlos", "carlos@mail.com", "abcdef"),
            3L, new Usuario(3L, "Elena", "elena@mail.com", "ghijkl"),
            4L, new Usuario(4L, "Fernando", "fernando@mail.com", "mnopqr"),
            5L, new Usuario(5L, "Gabriela", "gabriela@mail.com", "stuvwx"));

    public Mono<UsuarioDTO> obtenerPerfil(Long id) {
        // Mono.justOrEmpty crea un Mono con el usuario si existe, o un Mono.empty() si
        // es null
        return usuarioRepository.findById(id)
                .map(usuario -> new UsuarioDTO(usuario.id(), usuario.nombre(), usuario.email()))
                .switchIfEmpty(Mono.error(new RuntimeException("Usuario no encontrado")));
    }

    @Transactional
    public Mono<Void> cargarDatos() {
        return Flux.fromIterable(baseDeDatos.values())
                .flatMap(template::insert)
                .then();
    }

}
