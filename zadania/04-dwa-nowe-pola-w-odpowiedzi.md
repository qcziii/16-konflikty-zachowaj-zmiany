# 04. Dwa nowe pola w odpowiedzi

**Ty:** w odpowiedzi o produkcie pole `available` (`true`, gdy stan > 0).

**Egzaminator:** produkt ma kategorię (`category` w encji, w `data.sql` i w odpowiedzi API).

## Start

```bash
git switch -c moje-04 origin/cw04-kursant
git merge origin/cw04-egzaminator
```

Konflikt w rekordzie `ProductResponse`: w liście pól i w wywołaniu konstruktora w `from()`.

## Do zrobienia

Odpowiedź API ma i `category`, i `available`, z poprawnymi wartościami. `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

Rekord to konstruktor z argumentami **po kolei**. Kolejność komponentów rekordu i kolejność argumentów w `new ProductResponse(...)` muszą się zgadzać. Tutaj typy są różne (`String` i `boolean`), więc pomyłkę złapie kompilator. Przy dwóch polach tego samego typu (np. dwa `String`) zamiana kolejności skompiluje się i po cichu poda wartości w złych polach.
</details>

## Pytania

1. Pokaż w `git diff HEAD...MERGE_HEAD`, co jeszcze zmienił egzaminator poza `ProductResponse`. Dlaczego te pliki nie miały konfliktu?
2. Co by się stało, gdyby egzaminator dodał `String category`, a Ty `String availability` i wkleiłbyś argumenty w odwrotnej kolejności? Który test by to złapał?
