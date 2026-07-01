# Aufgabe 3: Reflektion

## 1. Generics

Generics helfen im Zoo vor allem dabei, falsche Kombinationen von Gehegen und Tieren schon zur Compile-Zeit zu verhindern. Zum Beispiel kann ein `Aquarium` nur `Fish` enthalten, und es wäre gar nicht möglich, aus Versehen einen `Mammal` dort reinzupacken.

Ein konkretes Beispiel ist unser `Enclosure<T extends Animal>`. Dadurch kann ich z.B. kein `Enclosure<String>` erstellen, sondern nur echte Tier-Typen. Das verhindert viele Fehler, bevor das Programm überhaupt läuft.

## 2. Logging

Logging ist meiner meinung nach besser als einfaches `println`, weil man damit später genau nachvollziehen kann, was im System passiert ist, ohne den Code zu ändern. Außerdem kann man über Log-Level steuern, wie viele Infos man sehen will.

In meinem System würde ich `INFO` für normale Aufrufe von Methoden nutzen, `WARNING` wenn etwas nicht gefunden wird (z.B. ein Gehege), und `SEVERE` für echte Fehler, wo etwas kaputt ist.

## 3. Streams

Streams haben vieles einfacher und kürzer gemacht, vor allem bei Sachen wie “alle Tiere aus allen Gehegen holen” oder “nach Typ gruppieren”. Das ist viel "besser anzuschauen/cleaner" als verschachtelte Schleifen.

Manchmal wird es aber auch unübersichtlich, vor allem wenn mehrere `map`, `filter` und `collect` hintereinander kommen. Dann ist es manchmal schwer zu lesen, was genau Schritt für Schritt passiert.