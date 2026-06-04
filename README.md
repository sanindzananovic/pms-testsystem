# Projektmanagement-Testsystem (pms-testsystem)

Ein einfaches, Java-basiertes Projektmanagement-System. Es dient als
experimentelles Testsystem zur Evaluierung von LLM-gestuetzter Analyse von
objektorientiertem Design.

## Funktionsumfang

- Anlegen von Projekten
- Verwaltung von Tasks (Hinzufuegen, Zuweisen, Abschliessen)
- Generierung von Berichten in mehreren Formaten (CSV, HTML, Plain Text)
- Dateibasierte Persistenz
- E-Mail-Benachrichtigungen
- Statistische Auswertung (Fertigstellungsgrad, offene Tasks)

## Struktur

```
com.example.pms
├── Main                         Beispielablauf / Demo
├── model
│   ├── Project                  Projekt mit Taskliste
│   ├── ArchivedProject          archiviertes Projekt
│   └── Task                     einzelner Task
├── service
│   ├── IProjectService          Service-Schnittstelle
│   ├── ProjectManager           zentrale Projektsteuerung
│   └── StatisticsService        statistische Auswertung
├── notification
│   └── EmailNotificationService Versand von Benachrichtigungen
├── persistence
│   └── ProjectPersistence       Speichern/Laden (CSV)
└── report
    ├── ReportGenerator          Format-Dispatch
    └── ProjectReporter          Bericht-Fassade
```

## Bauen & Ausfuehren

```bash
mvn compile
mvn exec:java
```

Alternativ ohne Maven:

```bash
javac -d out (Get-ChildItem -Recurse -Filter *.java src | % FullName)
java -cp out com.example.pms.Main
```
