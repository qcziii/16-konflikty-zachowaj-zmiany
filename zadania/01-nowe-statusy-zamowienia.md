# 01. Dwa nowe statusy zamówienia

**Twoje zadanie (już zrobione na `cw01-kursant`):** opłacone zamówienie można wysłać: nowy status `SHIPPED`, przejście `PAID -> SHIPPED`.

**Egzaminator (na `cw01-egzaminator`):** nowe zamówienie można anulować: status `CANCELLED`, przejście `NEW -> CANCELLED`; anulowane jest ostateczne.

## Start

```bash
git switch -c moje-01 origin/cw01-kursant
git merge origin/cw01-egzaminator
```

Konflikt w `OrderStatus.java` i w `OrderService.canChange`.

## Do zrobienia

Po merge'u zamówienie ma 4 statusy i działają **wszystkie** przejścia: `NEW -> PAID`, `NEW -> CANCELLED`, `PAID -> SHIPPED`. `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

W enumie zostają obie stałe. W `switch` są dwie rzeczy naraz: obie strony zmieniły jedną linię (`case NEW` / `case PAID`) i obie dopisały nowy `case`. Przejdź linia po linii: która strona zmieniła tę linię względem bazy? Jeżeli tylko jedna, bierzesz jej wersję. Kompilator pomoże: `switch` po enumie bez `default` musi obsłużyć wszystkie stałe.
</details>

## Pytania

1. Dlaczego zostawienie w `switch` tylko wersji egzaminatora (przy obu stałych w enumie) kończy się błędem kompilacji, a nie cichą utratą funkcji? Kiedy byłoby cicho?
2. Czy kolejność stałych w enumie ma znaczenie? Co by się stało, gdyby kolumna `status` była zapisywana jako `ORDINAL` zamiast `STRING`?
