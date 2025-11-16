# Taschenrechner
## **Phase 1: Basic Calculator**

**Konzepte:** Klassen, Methoden, grundlegende OOP

- Einfache Konsolenrechner für +, -, *, /
- Input über Scanner
- Fehlerbehandlung: Division durch Null

## **Phase 2: Operation Hierarchy**

**Konzepte:** Vererbung, Abstrakte Klassen, Polymorphie

- Abstrakte Klasse `Operation`
- Konkrete Klassen: `Addition`, `Subtraction`, `Multiplication`, `Division`
- Factory Pattern für Operation-Auswahl

## **Phase 3: Advanced Operations**

**Konzepte:** Exceptions, DRY-Prinzip

- Potenz, Wurzel, Logarithmus
- Custom Exceptions (z.B. `InvalidOperationException`)
- Mehr mathematische Funktionen

## **Phase 4: Memory & History**

**Konzepte:** Collections, Streams, Generics

- Berechnungshistorie speichern
- Stream-API für Statistiken (Durchschnitt, Max, Min)
- `List<Calculation>` mit Generics

## **Phase 5: Scientific Calculator**

**Konzepte:** Method Chaining, Visitor Pattern

- Trigonometrische Funktionen
- Komplexe Ausdrücke
- Optional: Iterator über Berechnungsschritte