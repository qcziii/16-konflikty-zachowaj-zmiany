# 09. Te same dane startowe

**Ty:** nowy produkt w `data.sql`: Piórnik (id 5). Twoje testy używają go po id.

**Egzaminator:** nowy produkt w `data.sql`: Długopis (id 5).

## Start

```bash
git switch -c moje-09 origin/cw09-kursant
git merge origin/cw09-egzaminator
```

Konflikt w `data.sql`: obie strony dopisały linię na końcu.

## Do zrobienia

W ofercie są oba produkty, aplikacja startuje, testy obu stron przechodzą. `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

„Wezmę obie linie” daje dwa produkty o id 5: aplikacja nie wystartuje (naruszenie klucza głównego), czerwone są **wszystkie** testy. Zachować obie zmiany to tu: zachować oba produkty, nie obie linie co do znaku. Któryś musi dostać inne id. Który? Przeczytaj testy obu stron i wybierz tak, żeby nie trzeba było zmieniać cudzego testu.
</details>

## Pytania

1. Jaki błąd był w logu przy „weź obie”? Gdzie go szukać, skoro `mvn test` mówi tylko, że kontekst się nie podniósł? (`target/surefire-reports/*-output.txt`)
2. Jak w prawdziwym projekcie (migracje Flyway/Liquibase) wyglądałby ten sam konflikt? Co, jeżeli obaj programiści nazwą migrację `V3__...`?
