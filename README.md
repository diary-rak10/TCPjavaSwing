# TCPjavaSwing

Projet Java Swing + sockets TCP (client/serveur) réalisé avec Maven.

## Description

Ce dépôt contient une petite application de communication TCP locale :

- un **serveur** qui écoute sur le port `12345` et affiche les messages reçus ;
- un **client** avec interface graphique Swing qui envoie un message au serveur.

L’objectif du projet est de montrer une base simple de communication réseau en Java avec interface desktop.

## Structure du dépôt

- `TCP/pom.xml` : configuration Maven du projet
- `TCP/src/main/java/Interface/ServeurUI.java` : serveur TCP avec interface Swing
- `TCP/src/main/java/Interface/ClientUI2.java` : client TCP Swing (version compacte)
- `TCP/src/main/java/Interface/ClientUI.java` : client TCP Swing (version formulaire NetBeans)
- `TCP/src/main/java/Interface/Serveur.java` : interface serveur générée (non utilisée pour l’écoute TCP)
- `TCP/src/main/java/com/mycompany/tcp/TCP.java` : point d’entrée Maven par défaut (`Hello World`)

## Fonctionnement réseau

- Adresse serveur : `127.0.0.1`
- Port : `12345`
- Protocole : TCP

Le client ouvre une connexion TCP, envoie la ligne de texte, puis ferme la connexion.  
Le serveur accepte les connexions successives et journalise les messages dans sa zone de texte.

## Prérequis

- Java **22** (le `pom.xml` utilise `maven.compiler.release=22`)
- Maven 3.9+

## Compilation

```bash
cd TCP
mvn clean compile
```

## Exécution

Lancer d’abord le serveur, puis le client dans un second terminal.

### 1) Serveur

```bash
cd TCP
mvn exec:java -Dexec.mainClass=Interface.ServeurUI
```

### 2) Client

```bash
cd TCP
mvn exec:java -Dexec.mainClass=Interface.ClientUI2
```

Alternative client (UI NetBeans) :

```bash
cd TCP
mvn exec:java -Dexec.mainClass=Interface.ClientUI
```

## Notes

- Le dossier `TCP/target/` contient les artefacts générés à la compilation.
- Le projet ne contient pas de tests automatisés à ce stade.
