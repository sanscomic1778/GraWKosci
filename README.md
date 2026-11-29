# Gra w kości
Prosta aplikacja mobilna na system Android, stworzona w Android Studio przy użyciu języka Java i XML.

## Opis aplikacji
Aplikacja umożliwia losowanie pięciu kości. Po każdym rzucie obliczany jest wynik na podstawie wartości, które wystąpiły co najmniej dwa razy. Punkty są dodawane do łącznego wyniku gry.

## Funkcjonalności
- Losowanie pięciu kości (wartości od 1 do 6).
- Wyświetlanie wylosowanych kości.
- Obliczanie punktów za powtarzające się wartości.
- Sumowanie punktów z kolejnych rzutów.
- Resetowanie wyniku gry i kości.

## Technologie
- Java
- XML
- Android Studio

## Zasady punktacji
Punkty przyznawane są za każdą wartość, która wystąpiła co najmniej dwa razy.

Przykład: dla rzutu `2, 5, 2, 1, 5` wynik wynosi **14 punktów**:
- Dwie dwójki: 2 × 2 = 4 punkty.
- Dwie piątki: 5 × 2 = 10 punktów.

Łącznie: **14 punktów**.
