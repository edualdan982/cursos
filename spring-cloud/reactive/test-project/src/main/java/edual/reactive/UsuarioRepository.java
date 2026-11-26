package edual.reactive;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UsuarioRepository extends ReactiveCrudRepository<Usuario, Long> {
    Flux<Usuario> findByNombre(String nombre);

    Mono<Usuario> findByEmail(String email);
}