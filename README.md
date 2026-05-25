# Bank App Assignment - Spring Boot

## Assumptions
- Does not require authentication
- Small amount of users so pagination is not required

## REST API Design
```
POST /accounts
GET /accounts
GET /accounts/{account_id}

POST /transactions
GET /transactions
GET /transactions/{transaction_id}
GET /transactions/account/{account_id}
```

## Setup
Requires Java 17.

Run `./mvnw clean spring-boot:run` in the root directory.
## Example CURL commands
### Accounts
#### Creating an account
```bash
curl --location 'localhost:8080/accounts' \
--header 'Content-Type: application/json' \
--data '{
    "ownerName":"Alice",
    "balance":100.00
}'
```
```bash
curl --location 'localhost:8080/accounts' \
--header 'Content-Type: application/json' \
--data '{
    "ownerName":"Bob",
    "balance":100.00
}'
```
#### List all accounts
```bash
curl --location 'localhost:8080/accounts'
```
#### View an account with id 1
```bash
curl --location 'localhost:8080/accounts/1'
```

### Transactions

#### Making a transfer from account 1 to account 2
```bash
curl --location 'localhost:8080/transactions' \
--header 'Content-Type: application/json' \
--data '{
    "fromAccountId": 1,
    "toAccountId": 2,
    "amount": 10.00
}'
```
#### View all transactions
```bash
curl --location 'localhost:8080/transactions'
```
#### View transaction with id 1
```bash
curl --location 'localhost:8080/transactions/1'
```
#### View transaction history for account with id 1
```bash
curl --location 'localhost:8080/transactions/accounts/1'
```
