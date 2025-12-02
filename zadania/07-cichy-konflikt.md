# 07. Cichy konflikt

**Ty:** powtórzenie zamówienia: `POST /api/orders/{id}/repeat` składa nowe zamówienie z tym samym produktem i ilością. Nowe klasy `RepeatOrderService` i `RepeatOrderController`.

**Egzaminator:** zamówienie wymaga e-maila klienta (`customerEmail` w `OrderRequest`, w encji i w odpowiedzi). Poprawił też istniejące testy.

## Start

```bash
git switch -c moje-07 origin/cw07-kursant
git merge origin/cw07-egzaminator
```

Merge przejdzie **bez konfliktu** i sam zrobi commit. Nie wierz mu.

## Do zrobienia

Projekt się kompiluje, powtórzone zamówienie działa i **ma ten sam e-mail co oryginał**. Napraw to w osobnym commicie albo poprawką merge'a (`git commit --amend`, bo merge nie jest jeszcze nigdzie wypchnięty). `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

Git porównuje tekst, nie kod. Egzaminator zmienił rekord `OrderRequest` (nowy komponent = nowy konstruktor), a Ty w nowym pliku wołasz stary konstruktor. Żadna linia nie została zmieniona przez obie strony, więc konfliktu nie ma, ale kompilacja leży. Bezpieczny nawyk: `git merge --no-commit ...`, potem `mvn test`, dopiero potem commit.

Dlaczego „ten sam e-mail”? Bo przekazanie `null` też się skompiluje (walidacja `@NotBlank` działa tylko na wejściu do kontrolera), a powtórzone zamówienie nie miałoby e-maila. Testy tego nie łapią: to część zadania, którą sprawdza prowadzący.
</details>

## Pytania

1. Dlaczego merge nie zgłosił konfliktu, skoro wynik się nie kompiluje?
2. Jak zrobić merge tak, żeby git nie robił commita sam? Dlaczego to dobry nawyk na egzaminie?
