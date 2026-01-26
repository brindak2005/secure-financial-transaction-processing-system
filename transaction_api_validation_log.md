# Day 3 Log — Transaction API + Validation

## What I built
- Created a Transaction Request model with strict input validation
- Implemented POST/api/transactions endpoint
- Verified valid requests succeed and invalid requests are rejected (HTTP 400)

## Proof
Valid:
curl -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{"transactionId":"TX1001","userId":"U123","amountCents":5000}'

Invalid (expected 400):
curl -i -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{"transactionId":"","userId":"","amountCents":0}'

## Security relevance
- Prevents malformed or fraudulent transaction inputs from being processed
- Enforces clear data contracts before any persistence or balance updates
