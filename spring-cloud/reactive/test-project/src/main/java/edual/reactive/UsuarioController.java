package edual.reactive;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController 
@RequestMapping ("/api/usuarios")
class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping ("/{id}")
    public Mono<UsuarioDTO> getUsuario(@PathVariable Long id) {
        return service.obtenerPerfil(id);
    }

    @PostMapping("/cargar-datos")
    public Mono<Void> cargarDatos() {
        return service.cargarDatos();
    }
}