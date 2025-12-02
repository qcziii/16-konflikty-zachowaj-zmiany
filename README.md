# Konflikty: zachowaj zmiany drugiej osoby

Na live codingu egzaminator wrzuca swoje zmiany na gałąź, na której pracujesz, i robi się konflikt. Najczęstszy sposób, w jaki się go „rozwiązuje”, to kliknięcie **Accept Yours** (albo skasowanie bloku między `=======` a `>>>>>>>`). Kod się kompiluje, Twoje testy przechodzą, a funkcjonalność egzaminatora po cichu znika. Na egzaminie to oblanie, w pracy: błąd na produkcji i bardzo niezręczna rozmowa.

To repo ćwiczy jedną umiejętność: **po rozwiązaniu konfliktu działa i Twoja funkcjonalność, i funkcjonalność drugiej osoby**.

Uzupełnia repozytoria [07-crud-git-konflikty](https://github.com/qcziii/07-crud-git-konflikty) i [13-konflikty-git](https://github.com/qcziii/13-konflikty-git) (tam: mechanika gita, rebase, cherry-pick, śledztwo). Tutaj mechanika jest prosta, liczy się to, **co** zostaje w kodzie.

## Jak to jest zbudowane

Jedna mała aplikacja Spring Boot (sklep: produkty, zamówienia, statusy, rabaty), na `main` działa i ma testy. Każde ćwiczenie to **para gałęzi** wychodzących z `main`:

- `cwNN-kursant`: Twoja praca (już zacommitowana),
- `cwNN-egzaminator`: to, co w międzyczasie dorzucił egzaminator.

Każda strona dodaje **swoje testy** (`CwNNKursant...Test`, `CwNNEgzaminator...Test`). Testy jadą razem z kodem, więc po merge'u są w projekcie testy obu stron. Jeżeli zgubisz cudzą zmianę, jego testy będą czerwone. Jeżeli zgubisz swoją, Twoje. Do tego `MergeGuardTest` pilnuje, żeby nie zostały znaczniki konfliktu i żeby nikt nie usunął cudzych testów.

## Wymagania

- JDK 21+, Maven 3.9+ (albo IntelliJ z wbudowanym Mavenem), git
- `bash` dla `sprawdz.sh` (na Windows: **Git Bash**); bez basha wystarczy `mvn test`

## Jak pracować

```bash
git clone https://github.com/qcziii/16-konflikty-zachowaj-zmiany.git
cd 16-konflikty-zachowaj-zmiany

# 1. Własna gałąź z pracy "kursanta" (oryginalne gałęzie zostają nietknięte, możesz zaczynać od nowa)
git switch -c moje-01 origin/cw01-kursant

# 2. Wciągnij zmiany egzaminatora
git merge origin/cw01-egzaminator

# 3. Rozwiąż konflikty (procedura niżej), potem:
git add .
git commit            # bez -m: git podpowie komunikat merge'a

# 4. Sprawdzenie
./sprawdz.sh          # albo: mvn test
```

Ćwiczenie jest zrobione, gdy `sprawdz.sh` wypisze `WYNIK: wszystkie sprawdzenia przeszły`.

Od nowa: `git merge --abort` (w trakcie) albo nowa gałąź: `git switch -c moje-01b origin/cw01-kursant`.

Uwaga: **przed** merge'em `MergeGuardTest` na gałęzi kursanta jest czerwony (brakuje testów egzaminatora, jeszcze ich nie wciągnąłeś). To normalne.

## Procedura: zanim cokolwiek usuniesz

1. **Zobacz, co zrobiła druga strona, zanim spojrzysz na konflikt.**
   ```bash
   git log --oneline HEAD..MERGE_HEAD        # commity egzaminatora, których nie masz
   git diff HEAD...MERGE_HEAD                # wszystko, co zmienił egzaminator (od wspólnej bazy)
   git log --merge -p -- <plik>              # zmiany obu stron w konfliktowym pliku
   ```
   Powiedz jednym zdaniem: „egzaminator dodał X, ja dodałem Y”. Rozwiązanie musi mieć X i Y.
2. **Włącz pokazywanie bazy** (raz na zawsze): `git config --global merge.conflictStyle zdiff3`. Między `|||||||` a `=======` widzisz, jak było przed zmianami obu stron. Dopiero z bazą widać, kto co *zmienił*, a kto tylko *nie ruszał*.
3. **Rozwiązanie to prawie nigdy „moje” albo „jego”**. To zwykle: obie rzeczy, w dobrej kolejności, czasem przepisane (bo ktoś przeniósł kod gdzie indziej albo zmienił sygnaturę).
4. **Kompilacja i wszystkie testy przed commitem.** Merge bez konfliktu też może zepsuć build (ćwiczenie 07). Testy drugiej strony to jego specyfikacja: nie usuwaj ich i nie „poprawiaj” tak, żeby przechodziły.
5. **Sprawdź, co z cudzej zmiany przeżyło:**
   ```bash
   git diff MERGE_HEAD -- <plik>    # przed commitem: czym wynik różni się od wersji egzaminatora
   git diff HEAD^2 HEAD             # po commicie: to samo dla całego merge'a
   ```
   Każda różnica powinna być Twoją zmianą, a nie brakiem jego.

W IntelliJ: *Git > Merge...*, potem okno *Conflicts* i **Merge...** (trzy kolumny: Twoja, wynik, jego). Przyciski `>>` / `<<` przy każdym bloku biorą zmianę do wyniku, a da się wziąć **obie**. *Accept Yours* / *Accept Theirs* dla całego pliku to dokładnie ten błąd, który to repo ma oduczyć.

## Ćwiczenia

| # | Ćwiczenie | Co się dzieje | Poziom |
|---|---|---|---|
| 01 | [Dwa nowe statusy zamówienia](zadania/01-nowe-statusy-zamowienia.md) | enum + `switch`, obie strony dodały status | łatwy |
| 02 | [Dwa nowe endpointy](zadania/02-dwa-nowe-endpointy.md) | obie metody na końcu kontrolera i repozytorium | łatwy |
| 03 | [Dwie walidacje w jednej metodzie](zadania/03-dwie-walidacje-w-jednej-metodzie.md) | obie zostają, liczy się kolejność | łatwy/średni |
| 04 | [Dwa nowe pola w odpowiedzi](zadania/04-dwa-nowe-pola-w-odpowiedzi.md) | rekord DTO: pola i wywołanie konstruktora | średni |
| 05 | [Dwie nowe właściwości w konfiguracji](zadania/05-konfiguracja-yml.md) | `application.yml` + `@ConfigurationProperties` | średni |
| 06 | [Refaktoryzacja kontra poprawka](zadania/06-refaktoryzacja-kontra-poprawka.md) | egzaminator przeniósł metodę, Ty ją zmieniłeś | średni/trudny |
| 07 | [Cichy konflikt](zadania/07-cichy-konflikt.md) | merge bez konfliktu, build czerwony | średni |
| 08 | [Zmiana w usuniętym pliku](zadania/08-zmiana-w-usunietym-pliku.md) | modify/delete: poprawka musi przejść do nowej klasy | średni/trudny |
| 09 | [Te same dane startowe](zadania/09-te-same-dane-startowe.md) | `data.sql`: „weź obie” wywala aplikację | średni |
| 10 | [Rebase zamiast merge'a](zadania/10-rebase-zamiast-merge.md) | konflikt na każdym Twoim commicie, odwrócone ours/theirs | średni |
| 11 | [Symulacja egzaminu](zadania/11-symulacja-egzaminu.md) | 3 commity egzaminatora, kilka plików, poprawka w testach | trudny, 25 min |

Proponowana kolejność na jedne zajęcia: 01, 03, 06, 07, 08, 11. Reszta do domu.

## Zasady

- Nie usuwaj i nie wyłączaj testów (ani swoich, ani egzaminatora). Jeżeli cudzy test jest czerwony, to znaczy, że zgubiłeś jego zmianę.
- Wolno (a czasem trzeba) zmienić **swój** kod lub **swój** test, żeby pasował do zmiany egzaminatora. Jeżeli zmieniasz coś po stronie egzaminatora, umiej uzasadnić, dlaczego jego zachowanie się nie zmienia.
- Nie zmieniaj `MergeGuardTest`, `sprawdz.sh`, `scripts/`.
- Każde zadanie ma pytania na koniec. Odpowiedz na nie (na głos albo w notatce), zanim uznasz ćwiczenie za skończone.
