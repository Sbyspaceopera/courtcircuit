# CourtCircuit

Online shop for local products, in French and in English.

### Launch
Requires Java 26 and Docker (running).

- IntelliJ : build the gradle file and click the "play" icon
- Terminal : `./gradlew bootRun`

The site is then available on http://localhost:8080

### Login
- Login : `alice` </br>
- Password : `CourtCircuit123!`

### Tests
```
docker compose up -d
./gradlew test
```

### Database
`SQL/init.sql` creates the tables and the demo data. After a change in this file, recreate the database (this deletes all its data) :

```
docker compose down -v
```

### Payment
Payments use the PayPal sandbox : no real money is involved.

After the payment, the order is "to be verified". The seller checks the money received on PayPal, then confirms the order :

```sql
UPDATE customer_order
SET payment_status = 'PAID', payment_reference = '<PayPal transaction id>', payment_date = NOW()
WHERE id = <order number> AND payment_status = 'TO_VERIFY';
```
