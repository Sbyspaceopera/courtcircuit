# CourtCircuit

Online shop for local products, in French and in English.

### Requirements
- Java 26
- Docker, running (the database is started from `compose.yaml` and uses port 5432)

### Launch
**For IntelliJ** : build the gradle file and click the "play" icon </br>
**Else** : `./gradlew bootRun` (Windows : `gradlew bootRun`)

The site is then available on http://localhost:8080

### Login :
login : `alice` </br>
password : `CourtCircuit123!`

### Tests
Start the database first : one of the tests starts the whole application.

```
docker compose up -d
./gradlew test
```

### Database
`SQL/init.sql` creates the tables and the demo data. Docker runs it only when the database is created.
After a change in this file, recreate the database (this deletes all its data) :

```
docker compose down -v
```

To add a product or a category, also add its name in `product_translation` or `category_translation`.
If it is translated in only one language, the site shows that language. Without any translation, it is not shown.

### Payment
Payments use the PayPal sandbox : no real money is involved.
The seller account is set in `application.properties`. To pay, use a personal test account from the PayPal sandbox.
