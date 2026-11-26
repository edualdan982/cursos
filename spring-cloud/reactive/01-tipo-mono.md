# TIPO MONO

## Introducción
En el desarrollo backend con Spring WebFlux, cada petición HTTP que espera un único resultado —como buscar un usuario por ID, guardar un registro o ejecutar una acción sin cuerpo de respuesta— se modela de forma no bloqueante. El tipo Mono de Project Reactor es la pieza fundamental que permite representar operaciones asíncronas de cero o un elemento sin detener el hilo de ejecución, maximizando la escalabilidad de tus servicios fullstack.

---

## Conceptos

### ¿Qué es uin Publisher Mono y sus Casos de Uso?

Un `Mono` es una implementación de la especificación Reactive Streams(`Publisher`) **diseñada para emitir como máximo un elemento** y luego finalizar con una señal de éxito (`OnComplete`), o bien fallar con una señal de error (`onError`). A diferencia de un flujo continuo de múltiples eventos, `Mono` encapsula una promesa reactiva diferida: no ejecuta ningún trabajo hasta que alguien se suscribe a él.

Sus casos de uso más habituales en Spring WebFlux incluyen:
- **Consultas unitarias a la base de dato reactivas:** obtener un regsitro específico mediante un identificador único(por ejemplo; `findById`)
- **Operacioens de escritura o actualización:** insertar modificar una entidad y devolver el recurso resultante.
- **Operacioens sin valor de retorno:** representar tareas completadas que solo notifican éxito o error mediante un `Mono` vacio(`Void`), como eliminar un registro(`deleteById`).
- **Llamadas a API's externas con WebClient:** procesar la respuesta única de una microservicio remoto de forma asincrona.

### Comparación con los tipos tradicionales de Java
Para entender como gestiona `Mono` los estados de ausencia o presencia de un dato, conviene contrastarlo con las alternativas tradicionales de java.

| Caracteristica | Valor Directo/Optional | CompletableFuture | Mono(Project Reactor) | 
|---|---|---|---|
| *Ejecución* | Sincrona y Bloqueante | Asíncrona y ansiosa(eager) | Asíncrona y perezosa(lazy) |
| *Cardinalidad* | 0 o 1 elemento	| Exactamente 1 resultado o error | 0 o 1 elemento, o error |
| *Cancelación* |	No aplica	| Limitada |	Soportada nativamente por suscripción |
| *Composición reactiva* | Funcional básica (map, flatMap) | Limitada (thenApply, thenCompose) | Completa (reintentos, timeouts, fallbacks)|


Mientras que Optional resuelve la ausencia de valor en memoria de forma síncrona y CompletableFuture inicia su ejecución en el momento en que se instancia, Mono combina ambas capacidades de manera perezosa: define toda la tubería de transformación y manejo de errores antes de ejecutar la operación, disparándola únicamente cuando un suscriptor (como el motor Netty en WebFlux) solicita el dato.

## Ejemplos prácticos
Ahora pondremos en práctica la creación y transformación de flujos con `Mono`, abordando tanto escenarios con un valor presente como fuentes vacías.

**Ejemplo 1: Creación Y Transformación De Un Mono Con Valor**

Implementar un servicio que obtenga el nombre de un producto por su identificador y lo formatee en mayúsculas de forma asíncrona.