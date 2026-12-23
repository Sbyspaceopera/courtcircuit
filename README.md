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

Set the `PAYPAL_PDT_TOKEN` environment variable to the PDT token of the seller account. Without it, orders stay pending.
