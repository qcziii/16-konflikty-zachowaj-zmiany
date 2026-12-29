# 11. Symulacja egzaminu (25 minut)

Odpal stoper. Na egzaminie czasu jest mało, a „szybko, byle się kompilowało” to dokładnie to, co gubi cudze zmiany.

**Ty (2 commity):**
1. anulowanie zamówienia: `POST /api/orders/{id}/cancel`, tylko dla `NEW`, towar wraca na magazyn,
2. czytelny błąd 400 dla złej wartości parametru (np. `?status=WYSLANE`).

**Egzaminator (3 commity):**
1. wymagany e-mail klienta w zamówieniu,
2. błąd 400 z listą niepoprawnych pól (`errors`),
3. filtrowanie zamówień po statusie: `GET /api/orders?status=PAID`.

## Start

```bash
git switch -c moje-11 origin/cw11-kursant
git merge origin/cw11-egzaminator
```

## Do zrobienia

Wszystkie 5 funkcji działa. `./sprawdz.sh` na zielono. Potem przejrzyj `git show --remerge-diff HEAD` (albo `git diff HEAD^2 HEAD`) i powiedz własnymi słowami, co zrobiłeś z każdym konfliktem.

<details><summary>Wskazówka (dopiero gdy utkniesz)</summary>

- Najpierw `git log --oneline HEAD..MERGE_HEAD` i `git diff HEAD...MERGE_HEAD --stat`: lista tego, co musi przeżyć.
- Nie każdy plik zmieniony przez obie strony ma konflikt. Sprawdź też te, które git połączył sam.
- Po rozwiązaniu konfliktów jeden z **Twoich** testów będzie czerwony, choć Twoja funkcja działa. Przeczytaj komunikat: zmieniły się zasady (egzaminator), a Twój test o tym nie wie. Poprawić swój test pod nowe zasady jest w porządku. Usunąć go albo osłabić: nie.
</details>

## Pytania

1. Który plik zmieniły obie strony, a konfliktu nie było? Czy wynik jest poprawny?
2. Który Twój test musiałeś zmienić i dlaczego to nie jest „oszukiwanie testów”?
