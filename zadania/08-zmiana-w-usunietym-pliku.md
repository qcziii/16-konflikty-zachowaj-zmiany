# 08. Zmiana w usuniętym pliku

**Ty:** poprawka: ceny mają być z przecinkiem, jak w polskim sklepie (`19,99 zł`, nie `19.99 zł`). Zmieniłeś `common/PriceFormatter`.

**Egzaminator:** etykiety cen pokazują stan magazynu (`149.00 zł (ostatnie sztuki)`, `89.50 zł (niedostępny)`). Napisał nową klasę `product/PriceLabels`, a `PriceFormatter` **usunął**.

## Start

```bash
git switch -c moje-08 origin/cw08-kursant
git merge origin/cw08-egzaminator
```

Konflikt typu **modify/delete**: plik, który zmieniłeś, po drugiej stronie nie istnieje. W pliku nie będzie znaczników, git zostawi Twoją wersję i poczeka na decyzję (`git status`: `deleted by them`).

## Do zrobienia

Etykiety mają i przecinek, i dopisek o stanie (`149,00 zł (ostatnie sztuki)`). `PriceFormatter` jest usunięty (`git rm`), nikt go już nie używa. `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

`git add PriceFormatter.java` (zostaw plik) kompiluje się i przechodzą... prawie wszystkie testy. Twoja poprawka siedzi w pliku, którego nikt już nie woła. `git rm` (usuń) to zgoda z egzaminatorem i utrata poprawki. Dobre rozwiązanie: usuń plik **i** przenieś poprawkę do `PriceLabels`. Co dokładnie zmieniłeś? `git diff MERGE_HEAD...HEAD -- src/main/java/pl/kurs/shop/common/PriceFormatter.java` (albo `git log -p ORIG_HEAD -1`).
</details>

## Pytania

1. Dlaczego w pliku nie ma znaczników `<<<<<<<`? Skąd wiadomo, że jest konflikt?
2. Gdyby egzaminator tylko przemianował plik (bez większych zmian treści), git zwykle sam przeniósłby Twoją poprawkę. Dlaczego tutaj nie mógł?
