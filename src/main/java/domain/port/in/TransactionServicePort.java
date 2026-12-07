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