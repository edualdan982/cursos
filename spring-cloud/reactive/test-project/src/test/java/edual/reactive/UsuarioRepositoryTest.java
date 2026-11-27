package edual.reactive;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import reactor.test.StepVerifier;

@DataR2dbcTest
class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository repository;

    @BeforeEach
    void limpiar() {
        repository.deleteAll().block();
    }

    @Test
    void deberiaGuardarYBuscarUsuario() {
        Usuario nuevo = new Usuario(null, "Ana", "ana@ejemplo.com", "123456");

        StepVerifier.create(repository.save(nuevo))
                .expectNextMatches(guardado -> guardado.id() != null && guardado.nombre().equals("Ana"))
                .verifyComplete();

        StepVerifier.create(repository.findByNombre("Ana"))
                .expectNextCount(1)
                .verifyComplete();
    }
}