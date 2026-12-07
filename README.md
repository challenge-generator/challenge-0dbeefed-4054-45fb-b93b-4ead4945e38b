# Desarrollo de Servicios REST en Banca

Como desarrollador senior en un banco, debes construir un servicio REST que maneje transacciones financieras. El servicio debe cumplir con los estándares REST, utilizando adecuadamente los códigos de estado HTTP y manejando los verbos principales (GET, POST, PUT, DELETE). Además, debes comprender la diferencia entre PUT y PATCH y asegurar la idempotencia en las operaciones. El servicio interactúa con el sistema de gestión de cuentas (SGA) para procesar las transacciones.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Construcción de Servicios REST Robustos y Escalables |
| **Nivel** | senior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Implementación de Endpoints Básicos

**Objetivo:** Crear endpoints REST para crear, leer, actualizar y eliminar transacciones financieras.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa endpoints para las operaciones CRUD sobre transacciones financieras.
- Utiliza los códigos de estado HTTP adecuados para cada operación.
- Asegúrate de que los endpoints manejen correctamente los verbos REST (GET, POST, PUT, DELETE).

**Entregable:** Endpoints REST funcionales para operaciones CRUD sobre transacciones financieras.

<details>
<summary>Pistas de conocimiento</summary>

- Revisa la documentación de Spring Boot para crear endpoints REST.
- Consulta la especificación REST para entender los códigos de estado HTTP y los verbos.

</details>

### Fase 2: Manejo de PUT vs PATCH y Idempotencia

**Objetivo:** Implementar endpoints que distingan entre PUT y PATCH y aseguren la idempotencia.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa endpoints para actualizar transacciones financieras utilizando PUT y PATCH.
- Asegúrate de que los endpoints PUT sean idempotentes.
- Documenta la diferencia entre PUT y PATCH en el contexto de tu servicio.

**Entregable:** Endpoints REST que distinguen entre PUT y PATCH y aseguran la idempotencia en las operaciones de actualización.

<details>
<summary>Pistas de conocimiento</summary>

- Lee sobre las diferencias entre PUT y PATCH en la especificación REST.
- Investiga cómo asegurar la idempotencia en los endpoints REST.

</details>

### Fase 3: Optimización y Escalabilidad

**Objetivo:** Optimizar y asegurar la escalabilidad del servicio REST.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Documentar cómo las piezas p1, p2, p3 y p4 contribuyen a la escalabilidad y robustez del servicio.
- Explicar cómo se manejan los errores y códigos de estado HTTP en las pruebas de aceptación.
- Incluir ejemplos de cómo se asegura la idempotencia en los endpoints PUT.

**Entregable:** Documentación de las decisiones de diseño para optimización y escalabilidad, vinculada a las piezas implementadas y sus pruebas de aceptación.

<details>
<summary>Pistas de conocimiento</summary>

- Lee sobre patrones de diseño para optimizar y escalar servicios REST.
- Consulta la documentación de Spring Boot para implementar medidas de escalabilidad.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son los códigos de estado HTTP y por qué son importantes en un servicio REST?
- **paraQueSirve**: ¿Para qué se utilizan los verbos REST (GET, POST, PUT, DELETE) en un servicio?
- **comoSeUsa**: ¿Cómo se implementa un endpoint PUT idempotente en Spring Boot?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar servicios REST y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones de diseño se deben tomar para optimizar y escalar un servicio REST?

## Criterios de Evaluacion

- Implementación correcta de endpoints REST para operaciones CRUD.
- Uso adecuado de códigos de estado HTTP en los endpoints.
- Distinción clara entre PUT y PATCH en los endpoints.
- Implementación de idempotencia en los endpoints PUT.
- Optimización y escalabilidad del servicio REST.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de Endpoints Básicos | Implementación de endpoints REST básicos con manejo de códigos de estado HTTP | `src/main/java/infrastructure/inbound/TransactionController.java:TransactionController` | Los endpoints CRUD para transacciones financieras están implementados y funcionan correctamente.; Los códigos de estado HTTP se utilizan adecuadamente según la operación realizada.; Las respuestas incluyen los datos esperados o mensajes de error apropiados. | — | — |
| f1 — Implementación de Endpoints Básicos | Implementación de la lógica de negocio para transacciones financieras | `src/main/java/application/TransactionService.java:TransactionService` | Los endpoints CRUD para transacciones financieras están implementados y funcionan correctamente.; Los códigos de estado HTTP se utilizan adecuadamente según la operación realizada.; Las respuestas incluyen los datos esperados o mensajes de error apropiados. | — | — |
| f2 — Manejo de PUT vs PATCH y Idempotencia | Implementación de endpoints PUT y PATCH con manejo de idempotencia | `src/main/java/infrastructure/inbound/TransactionUpdateController.java:TransactionUpdateController` | El endpoint PUT actualiza completamente una transacción y es idempotente.; El endpoint PATCH actualiza parcialmente una transacción y no es idempotente.; Los códigos de estado HTTP reflejan correctamente el resultado de las operaciones PUT y PATCH. | — | — |
| f2 — Manejo de PUT vs PATCH y Idempotencia | Mapeo de errores a respuestas HTTP estandarizadas | `src/main/java/infrastructure/outbound/TransactionErrorMapper.java:TransactionErrorMapper` | El endpoint PUT actualiza completamente una transacción y es idempotente.; El endpoint PATCH actualiza parcialmente una transacción y no es idempotente.; Los códigos de estado HTTP reflejan correctamente el resultado de las operaciones PUT y PATCH. | — | — |
| f3 — Optimización y Escalabilidad | — | — | La documentación explica claramente las decisiones de diseño para optimización y escalabilidad.; Se vinculan las piezas implementadas con sus pruebas de aceptación correspondientes. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Utiliza adecuadamente con los códigos de estado HTTP (1xx, 2xx, 3xx, 4xx, 5xx) | sin ubicar | Restriccion no verificada en sin ubicar |
| Manejar los cuatro verbos principales (GET, POST, PUT, DELETE) | chequeo estatico (code): exige `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` | Verificada |
| Comprende la diferencia entre PUT y PATCH y entiende la propiedad de idempotencia | sin ubicar | Restriccion no verificada en sin ubicar |

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
