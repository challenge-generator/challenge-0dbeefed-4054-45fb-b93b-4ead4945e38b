# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Desarrollo de Servicios REST en Banca**.

| | |
|---|---|
| Tema | Construcción de Servicios REST Robustos y Escalables |
| Nivel | senior-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | hexagonal/clean |
| Tiempo estimado | 10 horas |

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- com.h2database:h2
- org.springdoc:springdoc-openapi-starter-webmvc-ui 2.10.1
- org.springframework.boot:spring-boot-starter-actuator
- org.springframework.boot:spring-boot-starter-data-jpa
- org.springframework.boot:spring-boot-starter-validation

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Implementación de Endpoints Básicos**: Endpoints REST funcionales para operaciones CRUD sobre transacciones financieras.
- **Fase 2 — Manejo de PUT vs PATCH y Idempotencia**: Endpoints REST que distinguen entre PUT y PATCH y aseguran la idempotencia en las operaciones de actualización.
- **Fase 3 — Optimización y Escalabilidad**: Documentación de las decisiones de diseño para optimización y escalabilidad, vinculada a las piezas implementadas y sus pruebas de aceptación.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/infrastructure/inbound/TransactionController.java` — La pieza p1 (Implementación de endpoints REST básicos con manejo de códigos de estado HTTP, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/TransactionService.java` — La pieza p2 (Implementación de la lógica de negocio para transacciones financieras, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/inbound/TransactionUpdateController.java` — La pieza p3 (Implementación de endpoints PUT y PATCH con manejo de idempotencia, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/outbound/TransactionErrorMapper.java` — La pieza p4 (Mapeo de errores a respuestas HTTP estandarizadas, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de Endpoints Básicos | Implementación de endpoints REST básicos con manejo de códigos de estado HTTP | `src/main/java/infrastructure/inbound/TransactionController.java:TransactionController` | Los endpoints CRUD para transacciones financieras están implementados y funcionan correctamente.; Los códigos de estado HTTP se utilizan adecuadamente según la operación realizada.; Las respuestas incluyen los datos esperados o mensajes de error apropiados. | — | — |
| f1 — Implementación de Endpoints Básicos | Implementación de la lógica de negocio para transacciones financieras | `src/main/java/application/TransactionService.java:TransactionService` | Los endpoints CRUD para transacciones financieras están implementados y funcionan correctamente.; Los códigos de estado HTTP se utilizan adecuadamente según la operación realizada.; Las respuestas incluyen los datos esperados o mensajes de error apropiados. | — | — |
| f2 — Manejo de PUT vs PATCH y Idempotencia | Implementación de endpoints PUT y PATCH con manejo de idempotencia | `src/main/java/infrastructure/inbound/TransactionUpdateController.java:TransactionUpdateController` | El endpoint PUT actualiza completamente una transacción y es idempotente.; El endpoint PATCH actualiza parcialmente una transacción y no es idempotente.; Los códigos de estado HTTP reflejan correctamente el resultado de las operaciones PUT y PATCH. | — | — |
| f2 — Manejo de PUT vs PATCH y Idempotencia | Mapeo de errores a respuestas HTTP estandarizadas | `src/main/java/infrastructure/outbound/TransactionErrorMapper.java:TransactionErrorMapper` | El endpoint PUT actualiza completamente una transacción y es idempotente.; El endpoint PATCH actualiza parcialmente una transacción y no es idempotente.; Los códigos de estado HTTP reflejan correctamente el resultado de las operaciones PUT y PATCH. | — | — |
| f3 — Optimización y Escalabilidad | — | — | La documentación explica claramente las decisiones de diseño para optimización y escalabilidad.; Se vinculan las piezas implementadas con sus pruebas de aceptación correspondientes. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Utiliza adecuadamente con los códigos de estado HTTP (1xx, 2xx, 3xx, 4xx, 5xx) | sin ubicar | Restriccion no verificada en sin ubicar |
| Manejar los cuatro verbos principales (GET, POST, PUT, DELETE) | chequeo estatico (code): exige `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` | Verificada |
| Comprende la diferencia entre PUT y PATCH y entiende la propiedad de idempotencia | sin ubicar | Restriccion no verificada en sin ubicar |

## Lo que falta y tenes que completar

No se detectaron huecos: estan los archivos declarados, el boilerplate del stack y ninguna referencia quedo colgando. Igual corre el comando de verificacion — que los archivos existan no garantiza que compilen.

### Presentes (14)

- `src/main/java/Application.java`
- `pom.xml`
- `src/main/java/domain/model/Transaction.java`
- `src/main/java/domain/model/TransactionRequest.java`
- `src/main/java/domain/model/ErrorResponse.java`
- `src/main/java/domain/port/in/TransactionServicePort.java`
- `src/main/java/domain/port/out/TransactionRepositoryPort.java`
- `src/main/java/infrastructure/outbound/TransactionRepository.java`
- `src/main/java/infrastructure/inbound/TransactionController.java`
- `src/main/java/application/TransactionService.java`
- `src/main/java/infrastructure/inbound/TransactionUpdateController.java`
- `src/main/java/infrastructure/outbound/TransactionErrorMapper.java`
- `src/main/java/application.properties`
- `src/main/java/infrastructure/controller/TransactionController.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/bank/transactions/domain` (ausente)
- `src/main/java/com/bank/transactions/application` (ausente)
- `src/main/java/com/bank/transactions/infrastructure/inbound` (ausente)
- `src/main/java/com/bank/transactions/infrastructure/outbound` (ausente)
- `src/main/java/com/bank/transactions/infrastructure/config` (ausente)
- `src/main/resources` (ausente)
- `src/test/java/com/bank/transactions` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **hexagonal/clean**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Senior L2
- Brecha que el reto ataca: Desarrolla servicios REST que cumplan con los estándares: Utiliza adecuadamente con los códigos de estado HTTP (1xx, 2xx, 3xx, 4xx, 5xx), manejar los cuatro verbos principales (GET, POST, PUT, DELETE), comprende la diferencia entre PUT y PATCH y entiende la propiedad de idempotencia.
- Mision: Refuerzo intenso post-IAEVA: dominar completamente REST robustos

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
