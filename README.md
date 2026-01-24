## Documentation

### Diagramme PlantUML

Pour afficher le diagramme de classes class.puml:
- Installer l'extension PlantUML.
- Appuyer sur ALT + D depuis le fichier.

![Diagramme de classes](docs/class.png)
## Build

### Installation

Ce projet utilise le système de build Maven, disponible sur: https://maven.apache.org/.

### Compilation et execution

Pour simplement compiler le projet (avec maven):
```bash
mvn clean
mvn compile
```

Pour compiler et executer le main:
```bash
mvn compile exec:java
```

Pour lancer les tests:
```bash
mvn test
```