# TCPjavaSwing

Petit projet Java Swing de démonstration d’échange de messages via TCP.

## Contenu du projet

Le code Maven est dans le dossier `TCP/` :

- `Interface.ServeurUI` : interface serveur qui écoute sur le port `12345` et affiche les messages reçus.
- `Interface.ClientUI` / `Interface.ClientUI2` : interfaces client qui envoient un message au serveur.

## Prérequis

- Java **22** (le `pom.xml` utilise `maven.compiler.release=22`)
- Maven 3.9+

## Compiler

```bash
cd TCP
mvn compile
```

## Lancer

Lancer le serveur :

```bash
cd TCP
mvn -Dexec.mainClass=Interface.ServeurUI exec:java
```

Dans un autre terminal, lancer un client :

```bash
cd TCP
mvn -Dexec.mainClass=Interface.ClientUI2 exec:java
```

Vous pouvez aussi démarrer `Interface.ClientUI` à la place de `ClientUI2`.

## Notes

- Le port utilisé par défaut est `12345`.
- Si votre JDK est inférieur à 22, la compilation Maven échouera (`release version 22 not supported`).
