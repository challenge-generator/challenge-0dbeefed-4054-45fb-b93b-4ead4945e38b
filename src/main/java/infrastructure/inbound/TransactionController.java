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