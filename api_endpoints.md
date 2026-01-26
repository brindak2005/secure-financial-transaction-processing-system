# API Endpoints

## POST /api/transactions
Accepts a transaction payload and validates input fields before processing.

### Request (JSON)
{
  "transactionId": "TX1001",
  "userId": "U123",
  "amountCents": 5000
}

### Validation Rules
- transactionId: required, not blank
- userId: required, not blank
- amountCents: required, must be >= 1

### Responses
- 200 OK: transaction accepted
- 400 Bad Request: validation failed
