package com.brinda.transaction.controller;

import com.brinda.transaction.model.TransactionRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TransactionController {

@PostMapping("/transactions")
public ResponseEntity<String> createTransaction(
@Valid @RequestBody TransactionRequest request) {

return ResponseEntity.ok(
"Transaction accepted: " + request.getTransactionId()
);
}
}
