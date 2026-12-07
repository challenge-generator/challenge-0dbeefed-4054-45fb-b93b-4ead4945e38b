# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/infrastructure/inbound/TransactionController.java` — La pieza p1 (Implementación de endpoints REST básicos con manejo de códigos de estado HTTP, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/TransactionService.java` — La pieza p2 (Implementación de la lógica de negocio para transacciones financieras, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/inbound/TransactionUpdateController.java` — La pieza p3 (Implementación de endpoints PUT y PATCH con manejo de idempotencia, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/outbound/TransactionErrorMapper.java` — La pieza p4 (Mapeo de errores a respuestas HTTP estandarizadas, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Senior L2

### Brecha de conocimiento
Desarrolla servicios REST que cumplan con los estándares: Utiliza adecuadamente con los códigos de estado HTTP (1xx, 2xx, 3xx, 4xx, 5xx), manejar los cuatro verbos principales (GET, POST, PUT, DELETE), comprende la diferencia entre PUT y PATCH y entiende la propiedad de idempotencia.

### Misión / candidato
Refuerzo intenso post-IAEVA: dominar completamente REST robustos

### Datos adicionales
Student scored 40% in IAEVA evaluation. Needs intensive practice on HTTP status codes, REST verbs, PUT vs PATCH distinction, and idempotence concepts. This challenge focuses on deep mastery of REST principles.

### Reto
- Tema: Construcción de Servicios REST Robustos y Escalables
- Seniority: senior-l2
- Tipo: practical
- Título: Desarrollo de Servicios REST en Banca
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Implementación de Endpoints Básicos — objetivo: Crear endpoints REST para crear, leer, actualizar y eliminar transacciones financieras. — entregable (NO resolver): Endpoints REST funcionales para operaciones CRUD sobre transacciones financieras.
- Fase 2: Manejo de PUT vs PATCH y Idempotencia — objetivo: Implementar endpoints que distingan entre PUT y PATCH y aseguren la idempotencia. — entregable (NO resolver): Endpoints REST que distinguen entre PUT y PATCH y aseguran la idempotencia en las operaciones de actualización.
- Fase 3: Optimización y Escalabilidad — objetivo: Optimizar y asegurar la escalabilidad del servicio REST. — entregable (NO resolver): Documentación de las decisiones de diseño para optimización y escalabilidad, vinculada a las piezas implementadas y sus pruebas de aceptación.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: src/main/java/Application.java ===
package com.pragma;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.pragma", "application", "domain", "infrastructure"})
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springdoc</groupId>
            <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
            <version>2.10.1</version>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/domain/model/Transaction.java ===
package domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Transaction(
    Long id,
    String accountId,
    BigDecimal amount,
    TransactionType type,
    TransactionStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public enum TransactionType {
        DEPOSIT, WITHDRAWAL, TRANSFER
    }

    public enum TransactionStatus {
        PENDING, COMPLETED, FAILED, REVERSED
    }
}

// === ARCHIVO: src/main/java/domain/model/TransactionRequest.java ===
package domain.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record TransactionRequest(
    @NotNull(message = "Account ID is required")
    String accountId,

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    BigDecimal amount,

    @NotNull(message = "Transaction type is required")
    Transaction.TransactionType type
) {
}

// === ARCHIVO: src/main/java/domain/model/ErrorResponse.java ===
package domain.model;

import java.time.LocalDateTime;

public record ErrorResponse(
    LocalDateTime timestamp,
    int status,
    String error,
    String message,
    String path
) {
}

// === ARCHIVO: src/main/java/domain/port/in/TransactionServicePort.java ===
package domain.port.in;

import domain.model.Transaction;
import domain.model.TransactionRequest;
import java.util.List;

/**
 * Puerto de entrada para el servicio de transacciones.
 * Define las operaciones disponibles para la gestión de transacciones.
 */
public interface TransactionServicePort {
    
    /**
     * Crea una nueva transacción.
     * Códigos de estado HTTP:
     * - 201 Created: Cuando la transacción se crea exitosamente
     * - 400 Bad Request: Cuando los datos de la solicitud son inválidos
     * - 500 Internal Server Error: Cuando ocurre un error interno
     */
    Transaction createTransaction(TransactionRequest request);
    
    /**
     * Obtiene una transacción por su ID.
     * Códigos de estado HTTP:
     * - 200 OK: Cuando se encuentra la transacción
     * - 404 Not Found: Cuando no existe la transacción
     */
    Transaction getTransactionById(Long id);
    
    /**
     * Obtiene todas las transacciones.
     * Códigos de estado HTTP:
     * - 200 OK: Siempre que la solicitud sea exitosa
     */
    List<Transaction> getAllTransactions();
    
    /**
     * Elimina una transacción por su ID.
     * Códigos de estado HTTP:
     * - 204 No Content: Cuando se elimina exitosamente
     * - 404 Not Found: Cuando no existe la transacción
     */
    void deleteTransaction(Long id);
    
    /**
     * Actualización completa (PUT).
     * PUT reemplaza completamente el recurso existente con los datos proporcionados.
     * Es IDEMPOTENTE: múltiples llamadas producen el mismo resultado que una sola llamada.
     * 
     * Códigos de estado HTTP:
     * - 200 OK: Cuando se actualiza exitosamente
     * - 404 Not Found: Cuando no existe la transacción
     * - 400 Bad Request: Cuando los datos de la solicitud son inválidos
     */
    Transaction updateTransactionFull(Long id, TransactionRequest request);
    
    /**
     * Actualización parcial (PATCH).
     * PATCH modifica solo los campos proporcionados, manteniendo los demás sin cambios.
     * NO es necesariamente IDEMPOTENTE: múltiples llamadas pueden producir resultados diferentes
     * si los campos enviados varían entre llamadas.
     * 
     * Códigos de estado HTTP:
     * - 200 OK: Cuando se actualiza exitosamente
     * - 404 Not Found: Cuando no existe la transacción
     * - 400 Bad Request: Cuando los datos de la solicitud son inválidos
     */
    Transaction updateTransactionPartial(Long id, TransactionRequest request);
}

// === ARCHIVO: src/main/java/domain/port/out/TransactionRepositoryPort.java ===
package domain.port.out;

import domain.model.Transaction;
import java.util.List;
import java.util.Optional;

public interface TransactionRepositoryPort {
    Transaction save(Transaction transaction);
    Optional<Transaction> findById(Long id);
    List<Transaction> findAll();
    void deleteById(Long id);
}

// === ARCHIVO: src/main/java/infrastructure/outbound/TransactionRepository.java ===
package infrastructure.outbound;

import domain.model.Transaction;
import domain.port.out.TransactionRepositoryPort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>, TransactionRepositoryPort {
    @Override
    default Transaction save(Transaction transaction) {
        return save(transaction);
    }

    @Override
    default Optional<Transaction> findById(Long id) {
        return findById(id);
    }

    @Override
    default List<Transaction> findAll() {
        return findAll();
    }

    @Override
    default void deleteById(Long id) {
        deleteById(id);
    }
}

// === ARCHIVO: src/main/java/infrastructure/inbound/TransactionController.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.inbound;

import domain.model.Transaction;
import domain.model.TransactionRequest;
import domain.port.in.TransactionServicePort;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionServicePort transactionService;

    public TransactionController(TransactionServicePort transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<Transaction> create(@Valid @RequestBody TransactionRequest request) {
      throw new UnsupportedOperationException("TODO(reto): create");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getById(@PathVariable Long id) {
      throw new UnsupportedOperationException("TODO(reto): GetMapping");
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAll() {
      throw new UnsupportedOperationException("TODO(reto): getAll");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
      throw new UnsupportedOperationException("TODO(reto): DeleteMapping");
    }
}

// === ARCHIVO: src/main/java/application/TransactionService.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.model.Transaction;
import domain.model.TransactionRequest;
import domain.port.in.TransactionServicePort;
import domain.port.out.TransactionRepositoryPort;

import java.time.LocalDateTime;
import java.util.List;

public class TransactionService implements TransactionServicePort {

    private final TransactionRepositoryPort transactionRepository;

    public TransactionService(TransactionRepositoryPort transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Transaction createTransaction(TransactionRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createTransaction");
    }

    @Override
    public Transaction getTransactionById(Long id) {
      throw new UnsupportedOperationException("TODO(reto): getTransactionById");
    }

    @Override
    public List<Transaction> getAllTransactions() {
      throw new UnsupportedOperationException("TODO(reto): getAllTransactions");
    }

    @Override
    public void deleteTransaction(Long id) {
      throw new UnsupportedOperationException("TODO(reto): deleteTransaction");
    }

    @Override
    public Transaction updateTransactionFull(Long id, TransactionRequest request) {
      throw new UnsupportedOperationException("TODO(reto): updateTransactionFull");
    }

    @Override
    public Transaction updateTransactionPartial(Long id, TransactionRequest request) {
      throw new UnsupportedOperationException("TODO(reto): updateTransactionPartial");
    }

    private void validateRequest(TransactionRequest request) {
      throw new UnsupportedOperationException("TODO(reto): validateRequest");
    }

    public static class TransactionNotFoundException extends RuntimeException {
        public TransactionNotFoundException(String message) {
            super(message);
        }
    }

    public static class ValidationException extends RuntimeException {
        public ValidationException(String message) {
            super(message);
        }
    }
}

// === ARCHIVO: src/main/java/infrastructure/inbound/TransactionUpdateController.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.inbound;

import domain.model.Transaction;
import domain.model.TransactionRequest;
import domain.port.in.TransactionServicePort;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionUpdateController {

    private final TransactionServicePort transactionService;

    public TransactionUpdateController(TransactionServicePort transactionService) {
        this.transactionService = transactionService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transaction> updateFull(
            @PathVariable Long id,
            @Valid @RequestBody TransactionRequest request) {
              throw new UnsupportedOperationException("TODO(reto): PutMapping");
            }

    @PatchMapping("/{id}")
    public ResponseEntity<Transaction> updatePartial(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {
              throw new UnsupportedOperationException("TODO(reto): PatchMapping");
            }

    private TransactionRequest buildPartialRequest(Map<String, Object> updates) {
      throw new UnsupportedOperationException("TODO(reto): buildPartialRequest");
    }
}

// === ARCHIVO: src/main/java/infrastructure/outbound/TransactionErrorMapper.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.outbound;

import domain.model.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class TransactionErrorMapper {

    @ExceptionHandler(TransactionNotFoundException.class)
    public ResponseEntity<ErrorResponse> mapNotFoundException(
            TransactionNotFoundException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> mapValidationException(
            ValidationException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> mapGenericException(
            Exception ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }

    public static class TransactionNotFoundException extends RuntimeException {
        public TransactionNotFoundException(String message) {
            super(message);
        }
    }

    public static class ValidationException extends RuntimeException {
        public ValidationException(String message) {
            super(message);
        }
    }
}

// === ARCHIVO: src/main/java/application.properties ===
# Server Configuration
server.port=8080

# H2 Database Configuration (in-memory for development)
spring.datasource.url=jdbc:h2:mem:transactionsdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true

# H2 Console (for development debugging)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Actuator Configuration
management.endpoints.web.exposure.include=health,info,metrics
management.endpoint.health.show-details=when-authorized

# OpenAPI/Swagger Configuration
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.enabled=true

# Logging Configuration
logging.level.org.springframework.web=INFO
logging.level.org.hibernate=INFO
logging.level.com.example=DEBUG

// === ARCHIVO: src/main/java/infrastructure/controller/TransactionController.java ===
package infrastructure.controller;

import domain.model.Transaction;
import domain.model.TransactionRequest;
import domain.port.in.TransactionServicePort;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de transacciones.
 * Utiliza códigos de estado HTTP apropiados según la operación:
 * - 1xx: Información (rareamente usado en REST)
 * - 2xx: Éxito (200 OK, 201 Created, 204 No Content)
 * - 3xx: Redirección
 * - 4xx: Error del cliente (400 Bad Request, 404 Not Found)
 * - 5xx: Error del servidor (500 Internal Server Error)
 */
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionServicePort transactionServicePort;

    public TransactionController(TransactionServicePort transactionServicePort) {
        this.transactionServicePort = transactionServicePort;
    }

    /**
     * Crea una nueva transacción.
     * HTTP Status: 201 Created - Cuando la transacción se crea exitosamente
     * HTTP Status: 400 Bad Request - Cuando los datos de la solicitud son inválidos
     * HTTP Status: 500 Internal Server Error - Cuando ocurre un error interno
     */
    @PostMapping
    public ResponseEntity<Transaction> createTransaction(@Valid @RequestBody TransactionRequest request) {
        Transaction transaction = transactionServicePort.createTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }

    /**
     * Obtiene una transacción por su ID.
     * HTTP Status: 200 OK - Cuando se encuentra la transacción
     * HTTP Status: 404 Not Found - Cuando no existe la transacción
     */
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        Transaction transaction = transactionServicePort.getTransactionById(id);
        if (transaction == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(transaction);
    }

    /**
     * Obtiene todas las transacciones.
     * HTTP Status: 200 OK - Siempre que la solicitud sea exitosa
     */
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return ResponseEntity.ok(transactionServicePort.getAllTransactions());
    }

    /**
     * Elimina una transacción por su ID.
     * HTTP Status: 204 No Content - Cuando se elimina exitosamente
     * HTTP Status: 404 Not Found - Cuando no existe la transacción
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionServicePort.deleteTransaction(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Actualización completa (PUT).
     * PUT reemplaza completamente el recurso existente con los datos proporcionados.
     * Es IDEMPOTENTE: múltiples llamadas producen el mismo resultado que una sola llamada.
     * 
     * HTTP Status: 200 OK - Cuando se actualiza exitosamente
     * HTTP Status: 404 Not Found - Cuando no existe la transacción
     * HTTP Status: 400 Bad Request - Cuando los datos de la solicitud son inválidos
     */
    @PutMapping("/{id}")
    public ResponseEntity<Transaction> updateTransactionFull(@PathVariable Long id, @Valid @RequestBody TransactionRequest request) {
        return ResponseEntity.ok(transactionServicePort.updateTransactionFull(id, request));
    }

    /**
     * Actualización parcial (PATCH).
     * PATCH modifica solo los campos proporcionados, manteniendo los demás sin cambios.
     * NO es necesariamente IDEMPOTENTE: múltiples llamadas pueden producir resultados diferentes
     * si los campos enviados varían entre llamadas.
     * 
     * HTTP Status: 200 OK - Cuando se actualiza exitosamente
     * HTTP Status: 404 Not Found - Cuando no existe la transacción
     * HTTP Status: 400 Bad Request - Cuando los datos de la solicitud son inválidos
     */
    @PatchMapping("/{id}")
    public ResponseEntity<Transaction> updateTransactionPartial(@PathVariable Long id, @Valid @RequestBody TransactionRequest request) {
        return ResponseEntity.ok(transactionServicePort.updateTransactionPartial(id, request));
    }
}
```
