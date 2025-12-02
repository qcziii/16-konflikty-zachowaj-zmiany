# 10. Rebase zamiast merge'a

Egzaminator mówi: „Bez merge commitów, przenieś swoją gałąź na moją (rebase)”.

**Ty (2 commity na `cw10-kursant`):**
1. `GET /api/orders/by-product/{productId}`: zamówienia danego produktu,
2. status `SHIPPED` (`PAID -> SHIPPED`).

**Egzaminator (2 commity na `cw10-egzaminator`):**
1. `GET /api/orders`: lista zamówień,
2. status `CANCELLED` (`NEW -> CANCELLED`).

## Start

```bash
git switch -c moje-10 origin/cw10-kursant
git rebase origin/cw10-egzaminator
```

Konflikt przy **każdym** Twoim commicie. Po rozwiązaniu: `git add ...` i `git rebase --continue` (nie `git commit`).

## Do zrobienia

Historia liniowa: commity egzaminatora, a na nich Twoje dwa. Działają wszystkie cztery funkcje. `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

W rebase **ours i theirs są odwrotnie**: „HEAD”/„ours” to gałąź egzaminatora (na którą przenosisz), „theirs” to Twój commit, który właśnie jest nakładany. Kliknięcie „Accept Yours” w IntelliJ w trakcie rebase'a bierze... wersję egzaminatora. Zamiast pamiętać, czytaj nagłówki znaczników i patrz na treść.

Przy pierwszym commicie nie ma jeszcze `SHIPPED`: rozwiązuj konflikt tylko tym, co wnosi **ten** commit.
</details>

## Pytania

1. Ile razy rozwiązywałeś konflikt w `OrderService` i dlaczego więcej niż raz?
2. Po rebase SHA Twoich commitów się zmieniły. Co by się stało, gdybyś miał już wypchniętą starą wersję gałęzi i zrobił `git push`?
