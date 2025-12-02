# 06. Refaktoryzacja kontra poprawka

**Ty:** rabat 10% od 20 sztuk (do tej pory był tylko 5% od 10 sztuk). Zmieniłeś prywatną metodę `OrderService.calculateTotal`.

**Egzaminator:** refaktoryzacja: liczenie ceny przeniósł do nowej klasy `PriceCalculator` (i przy okazji zaokrągla wynik do groszy). Z `OrderService` metodę `calculateTotal` **usunął**.

## Start

```bash
git switch -c moje-06 origin/cw06-kursant
git merge origin/cw06-egzaminator
```

Konflikt w `OrderService`: po jednej stronie metoda zmieniona, po drugiej usunięta.

## Do zrobienia

Liczenie ceny jest w `PriceCalculator` (jak chce egzaminator), z zaokrąglaniem, i ma Twój nowy próg rabatu. W `OrderService` nie ma starej metody. `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

To jest **najczęstszy** sposób gubienia zmian. Trzy złe wyjścia:
- zostawić w bloku konfliktu swoją metodę: wywołanie w `placeOrder` (połączone automatycznie) idzie już do `PriceCalculator`, więc Twoja metoda to martwy kod i Twój rabat nie działa;
- „Accept Yours” dla całego pliku: wraca też stare wywołanie, Twój rabat działa, ale refaktoryzacja egzaminatora (i zaokrąglanie) przepada, a `PriceCalculator` wisi nieużywany;
- „Accept Theirs”: znika Twoja zmiana.

Poprawnie: zgódź się na przeniesienie, a swoją zmianę **przenieś ręcznie** do `PriceCalculator`. Konflikt jest w `OrderService`, ale poprawka ląduje w pliku, którego konflikt w ogóle nie dotyczy.
</details>

## Pytania

1. Każde z trzech złych wyjść się kompiluje. Który test łapie które? Jak by to wyglądało bez testów?
2. Jak sprawdzić, dokąd egzaminator przeniósł kod? (`git log --merge`, `git show MERGE_HEAD`, `git diff HEAD...MERGE_HEAD --stat`.)
