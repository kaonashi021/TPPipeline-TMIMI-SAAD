# TP Jenkins Pipeline — TPPipeline-TMIMI-SAAD

## 1. Présentation du projet

Ce projet a été réalisé dans le cadre du TP **Jenkins Pipeline**.

L'objectif est de mettre en place une chaîne d'intégration continue (CI) permettant d'automatiser les principales étapes du cycle de vie d'un projet Java Maven : récupération du code source, compilation, exécution des tests unitaires et génération du fichier JAR.

Le projet utilise une application Java simple de calculatrice afin de vérifier le bon fonctionnement du processus d'intégration continue.

## 2. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java 17 | Développement de l'application |
| Maven | Gestion du projet et automatisation du build |
| JUnit 5 | Tests unitaires |
| Jenkins 2.528.2 | Automatisation du pipeline CI |
| Docker | Exécution de Jenkins dans un conteneur |
| Git | Gestion des versions |
| GitHub | Hébergement du code source |
| Eclipse IDE | Environnement de développement |

## 3. Structure du projet

```text
TPPipeline-TMIMI-SAAD/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── ma/emsi/tppipeline/
│   │           └── Calculatrice.java
│   │
│   └── test/
│       └── java/
│           └── ma/emsi/tppipeline/
│               └── CalculatriceTest.java
│
├── docs/
│   └── screenshots/
│       ├── docker_screenshot.png
│       ├── eclipse_screenshot.png
│       ├── structure_projet.png
│       ├── pipeline-overview.png
│       ├── build-success.png
│       └── console-output.png
│
├── .gitignore
├── Jenkinsfile
├── pom.xml
└── README.md
```

## 4. Application développée

L'application contient une classe `Calculatrice` proposant les opérations suivantes :

- Addition
- Soustraction
- Multiplication
- Division
- Gestion de la division par zéro

La classe `CalculatriceTest` contient cinq tests unitaires réalisés avec JUnit 5 afin de vérifier le fonctionnement de ces opérations.

## 5. Configuration du pipeline Jenkins

Le pipeline est défini dans le fichier `Jenkinsfile`, situé à la racine du projet.

Le job Jenkins est configuré avec les paramètres suivants :

- **Nom du job :** TPPipeline-TMIMI-SAAD
- **Type :** Pipeline
- **Source :** GitHub
- **Dépôt Git :** https://github.com/kaonashi021/TPPipeline-TMIMI-SAAD
- **Branche :** main
- **Fichier Pipeline :** Jenkinsfile
- **Version Maven :** 3.9.11

Jenkins récupère automatiquement le fichier `Jenkinsfile` depuis le dépôt GitHub et exécute les différentes étapes définies.

## 6. Étapes du pipeline

Le pipeline comprend quatre étapes principales :

### 6.1 Checkout

Récupération du code source depuis le dépôt GitHub à l'aide de l'étape `checkout scm`.

### 6.2 Build

Compilation du projet avec la commande :

```bash
mvn clean compile
```

Cette étape permet de vérifier que le code source peut être compilé correctement.

### 6.3 Test

Exécution des tests unitaires avec :

```bash
mvn test
```

Les tests permettent de vérifier les différentes opérations de la calculatrice ainsi que la gestion de la division par zéro.

### 6.4 Package

Génération du fichier JAR avec :

```bash
mvn package
```

Le fichier généré est placé dans le dossier `target/`.

## 7. Résultats obtenus

L'exécution du premier build Jenkins (**Build #1**) s'est terminée avec succès.

Les résultats des tests unitaires exécutés dans Eclipse sont les suivants :

| Indicateur | Résultat |
|---|---:|
| Nombre total de tests | 5 |
| Tests réussis | 5 |
| Échecs | 0 |
| Erreurs | 0 |

La durée totale du build Jenkins était d'environ **2 minutes et 5 secondes**.

Les étapes Checkout, Build, Test et Package ont toutes été exécutées avec succès.

## 8. Captures d'écran

### 8.1 Environnement Docker

Jenkins est exécuté dans un conteneur Docker.

![Conteneur Jenkins dans Docker](docs/screenshots/docker_screenshot.png)

### 8.2 Projet Java et tests unitaires

Présentation du projet dans Eclipse et résultats des cinq tests JUnit.

![Projet Eclipse et résultats JUnit](docs/screenshots/eclipse_screenshot.png)

### 8.3 Structure du projet

Organisation des fichiers et dossiers du projet.

![Structure du projet](docs/screenshots/structure_projet.png)

### 8.4 Vue globale du pipeline Jenkins

Visualisation des différentes étapes du pipeline et de leur exécution réussie.

![Pipeline Overview](docs/screenshots/pipeline-overview.png)

### 8.5 Résultat du build

Page du premier build Jenkins affichant le statut de réussite.

![Build Jenkins réussi](docs/screenshots/build-success.png)

### 8.6 Console Output

Journal d'exécution du pipeline Jenkins.

![Console Output](docs/screenshots/console-output.png)

## 9. Exécution locale du projet

Pour compiler et tester le projet localement, Maven doit être installé et configuré.

Depuis la racine du projet, exécuter :

```bash
mvn clean test
```

Pour générer le fichier JAR :

```bash
mvn package
```

## 10. Conclusion

Ce TP a permis de mettre en pratique les principes de l'intégration continue avec Jenkins.

La connexion entre GitHub et Jenkins, la configuration du pipeline dans le fichier `Jenkinsfile`, la compilation Maven, l'exécution des tests JUnit et la génération du fichier JAR ont permis de mettre en place une chaîne d'automatisation fonctionnelle.

Le premier build Jenkins s'est terminé avec succès, confirmant le bon déroulement des différentes étapes du pipeline.

---

**Dépôt GitHub :** https://github.com/kaonashi021/TPPipeline-TMIMI-SAAD

**Projet réalisé dans le cadre du TP Jenkins Pipeline.**