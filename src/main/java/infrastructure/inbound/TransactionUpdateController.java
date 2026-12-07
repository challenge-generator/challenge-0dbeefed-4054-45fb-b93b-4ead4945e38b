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