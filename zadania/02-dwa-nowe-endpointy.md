# 02. Dwa nowe endpointy

**Ty:** `GET /api/products/available`: tylko produkty, które są na stanie (posortowane po nazwie).

**Egzaminator:** `GET /api/products/search?name=...`: wyszukiwanie po fragmencie nazwy, bez względu na wielkość liter.

## Start

```bash
git switch -c moje-02 origin/cw02-kursant
git merge origin/cw02-egzaminator
```

Konflikt w `ProductController` i `ProductRepository`: obie strony dopisały metodę w tym samym miejscu (na końcu klasy).

## Do zrobienia

Oba endpointy działają, obie metody repozytorium są na miejscu, importy kompletne. `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

To najprostszy rodzaj konfliktu: „obie strony dopisały coś w tym samym miejscu”. Rozwiązanie: obie metody, jedna pod drugą. Uważaj na nawiasy klamrowe: blok konfliktu często zaczyna się lub kończy w środku metody i łatwo zgubić albo zdublować `}`. Sprawdź też importy (`@RequestParam`).
</details>

## Pytania

1. W IntelliJ, w oknie merge'a, jak wziąć **obie** zmiany z jednego bloku?
2. Dlaczego dwie osoby dopisujące metody „na końcu klasy” to najczęstsze źródło konfliktów? Jak zespoły to ograniczają?
