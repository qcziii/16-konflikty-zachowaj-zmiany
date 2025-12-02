# 05. Dwie nowe właściwości w konfiguracji

**Ty:** minimalna wartość zamówienia z konfiguracji: `shop.min-order-value: 10.00`. Taniej: 409.

**Egzaminator:** limit sztuk w zamówieniu z konfiguracji: `shop.max-quantity-per-order: 20`. Więcej: 409.

## Start

```bash
git switch -c moje-05 origin/cw05-kursant
git merge origin/cw05-egzaminator
```

Konflikt w `application.yml` i w rekordzie `ShopProperties`. Zauważ, że `OrderService` (gdzie obie strony też coś zmieniły) połączył się sam.

## Do zrobienia

Obie właściwości są w `application.yml`, obie w `ShopProperties`, obie zasady działają. `./sprawdz.sh` na zielono.

<details><summary>Wskazówka</summary>

W YAML-u wcięcie jest składnią. Obie właściwości muszą być pod **jednym** `shop:` z tym samym wcięciem. Dwa klucze `shop:` w jednym pliku to błąd (albo, zależnie od parsera, druga sekcja zastępuje pierwszą: znowu znika cudza zmiana).
</details>

## Pytania

1. Dlaczego `OrderService` nie miał konfliktu, choć obie strony zmieniły konstruktor? (Porównaj zmiany obu stron w tym pliku: `git diff HEAD~1 HEAD -- ...` na każdej gałęzi.)
2. Co się stanie, jeżeli w `ShopProperties` zostanie pole, którego nie ma w `application.yml`? Sprawdź: jaka wartość trafi do `int`, a jaka do `BigDecimal`?
