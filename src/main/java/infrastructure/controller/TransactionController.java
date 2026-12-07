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