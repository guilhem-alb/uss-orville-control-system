# USS-Orville-Control-System

## Structure

Le projet est divisé en 4 packages principaux:

### espace

Contient les classes servant à la simulation de l'espace en 3 dimensions dans lequel évolue le vaisseau:
- Un singleton Espace représentant l'espace dans sa globalité et contenant les objets
- ObjetSpatial représentant un objet existant dans l'espace
- ObjetAvecDistance une classe utilitaire utilisée pour quelques optimisations

### geometry

Contient une petite bibliothèque de classes utiles pour l'algebre linéaire et les opérations géomètriques dans l'espace:
- Vecteur3D la classe principale pour l'algèbre linéaire, contenant les opérations utiles associées
- Angle et AngleUnit, non utilisées dans le programme actuellement

### interfaceutilisateur

Contient les classes composant l'interface en TUI du programme:
- InterfaceUtilisateur singleton global représentant l'interface
- TerminalDisplayer, interface graphique dans laquelle on peut log des messages ou mettre à jour des emplacements d'affichage
- InterfaceGraphique, wrapper autour de TerminalDisplayer pour le spécialiser aux besoins du vaisseau
- LecteurEntree thread de lecture des commandes, non utilisé actuellement

### util

Contient les classes et interfaces utilitaires, pas spécifiques à un besoin métier en particulier:
- Publisher et Subscriber, interfaces correspondant au design-pattern du même nom

### vaisseau

Contient toutes les classe composants et servant au vaisseau et à sa simulation:
- le package composants contient les définitions des composants élémentaires du vaisseau et leurs interfaces
- le package systemes contient les systèmes internes et coordinateurs utilisé par le vaisseau
- PanneauDeControle, le point d'entrée pour donner des instructions au vaisseau depuis le reste du code
- Vaisseau, la classe représentant le vaisseau en lui même

### App

Le point d'entrée de l'application, construit un vaisseau, lui donne une destination pré-determinée et lance un thread de simulation.


## Documentation

### Diagrammes PlantUML

Pour afficher les différents diagrammes en .puml:
- Installer l'extension PlantUML.
- Appuyer sur ALT + D depuis le fichier.

ou utiliser plantuml directement.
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

Sinon une compilation classique avec *javac* et également possible.