# demo-app — TP Apache Maven

Projet Java Maven correspondant au TP « Automatiser le cycle de vie d’un projet Java avec Apache Maven ».

## Coordonnées Maven
- groupId : `edu.unchk.demo`
- artifactId : `demo-app`
- version : `1.0-SNAPSHOT`
- Java : JDK 21
- Tests : JUnit 5

## Structure complète
```text
demo-app/
├── pom.xml
├── .gitignore
├── README.md
├── mvnw
├── mvnw.cmd
├── .mvn/
│   └── wrapper/
└── src/
    ├── main/java/edu/unchk/demo/
    │   ├── App.java
    │   └── Calculatrice.java
    └── test/java/edu/unchk/demo/
        ├── AppTest.java
        └── CalculatriceTest.java
```

## Commandes à exécuter sur un ordinateur avec JDK 21 et Maven installés

Vérifier les outils :
```bash
java -version
javac -version
mvn -version
```

Lancer les tests :
```bash
mvn -B test
```

Compiler et créer le JAR :
```bash
mvn -B package
```

Lancer l’application :
```bash
java -jar target/demo-app-1.0-SNAPSHOT.jar
```

Générer le Maven Wrapper :
```bash
mvn -B wrapper:wrapper
```

Vérifier tout le cycle :
```bash
./mvnw -B clean verify
```

Initialiser Git :
```bash
git init
git add .
git commit -m "Initialisation du projet Maven"
git status
```

## Utilisation

Exécuter sans nom :
```bash
java -jar target/demo-app-1.0-SNAPSHOT.jar
# Bonjour !
```

Exécuter avec un nom composé :
```bash
java -jar target/demo-app-1.0-SNAPSHOT.jar Fatou Sow
# Bonjour, Fatou Sow !
```

La classe `Calculatrice` fournit l’addition, la soustraction, la multiplication et la division. Elle rejette :
- une division par zéro, y compris `-0.0` ;
- les opérandes qui ne sont pas des nombres finis ;
- les résultats numériques infinis ou dépassant les limites de `double`.

## Résultats vérifiés
- `./mvnw -B clean verify` doit se terminer par `BUILD SUCCESS`.
- Les tests JUnit couvrent les messages d’accueil et les opérations de la calculatrice.
- `./mvnw -B package` génère `target/demo-app-1.0-SNAPSHOT.jar`.
