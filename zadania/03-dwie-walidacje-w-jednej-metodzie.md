# 03. Dwie walidacje w jednej metodzie

**Ty:** w jednym zamówieniu maksymalnie 50 sztuk (`MAX_QUANTITY`). Przekroczenie: 409 i komunikat „Maksymalnie 50 szt. w jednym zamówieniu”.

**Egzaminator:** nie można zamówić więcej, niż jest w magazynie: 409 i komunikat „Brak towaru: dostępne N szt.”.

## Start

```bash
git switch -c moje-03 origin/cw03-kursant
git merge origin/cw03-egzaminator
```

Konflikt w `OrderService.placeOrder`: obie walidacje dopisane w tym samym miejscu.

## Do zrobienia

Obie walidacje działają. Przeczytaj testy obu stron: jedna z nich mówi też, **która walidacja ma być pierwsza**, gdy zamówienie łamie obie zasady. `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

Gdy obie strony dodają warunek w tym samym miejscu, „wziąć obie” to dopiero połowa decyzji. Druga połowa to kolejność. Zamówienie 120 kubków (w magazynie 100) łamie obie zasady: który komunikat ma zobaczyć użytkownik? Odpowiedź jest w `Cw03KursantTest`.
</details>

## Pytania

1. Gdyby nie było testu na kolejność, które rozwiązanie byłoby poprawne? Kogo zapytać?
2. Czy kolejność walidacji ma wpływ na stan magazynu po odrzuconym zamówieniu? Dlaczego?
