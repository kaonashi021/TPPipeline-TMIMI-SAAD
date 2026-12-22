# TP Pipeline CI/CD & Analyse SAST SonarQube — TPPipeline-TMIMI-SAAD

## 1. Présentation du projet

Ce projet a été réalisé dans le cadre du TP **DevOps : Jenkins Pipeline & Analyse SAST avec SonarQube**.

L'objectif est de mettre en place une chaîne d'intégration continue (CI) avec **Docker**, **Jenkins**, **Maven** et **SonarQube** permettant d'automatiser la récupération du code source, la compilation, l'exécution des tests unitaires JUnit 5, l'analyse statique de sécurité (SAST) et la génération du package JAR.

---

## 2. Technologies utilisées

| Technologie | Version / Rôle |
|---|---|
| **Java** | 17 (développement de l'application) |
| **Maven** | 3.9.11 (build, tests, `sonar-maven-plugin:3.11.0.3922`, packaging) |
| **JUnit 5** | 5.11.4 (5 tests unitaires dans `CalculatriceTest.java`) |
| **Jenkins** | 2.528.2 (orchestration du pipeline CI/CD dans Docker) |
| **SonarQube** | `sonarqube:lts-community` (9.9.8, analyse SAST dans Docker) |
| **Docker** | Conteneurisation sur le réseau partagé `devops-net` |
| **Git / GitHub** | Gestion de versions — branche `SonarQubePipeLine-SaadTmimi` |

---

## 3. Structure du projet

```text
TPPipeline-TMIMI-SAAD/
├── src/
│   ├── main/java/ma/emsi/tppipeline/
│   │   ├── Calculatrice.java
│   │   └── VulnerableService.java
│   └── test/java/ma/emsi/tppipeline/
│       └── CalculatriceTest.java
├── docs/
│   └── screenshots/
│       ├── docker_screenshot.png
│       ├── eclipse_screenshot.png
│       ├── structure_projet.png
│       ├── pipeline-overview.png
│       ├── build-success.png
│       ├── console-output.png
│       └── sonarqube-pipeline-overview.png
├── Jenkinsfile
├── pom.xml
├── rapport.pdf
└── README.md
```

---

## 4. Application Java et vulnérabilités SAST (`VulnerableService.java`)

En plus de la classe `Calculatrice.java` (et de ses 5 tests unitaires dans `CalculatriceTest.java`), le projet inclut `VulnerableService.java` contenant volontairement des vulnérabilités classiques destinées à l'analyse SAST :

| Méthode | Catégorie de vulnérabilité / Mauvaise pratique |
|---|---|
| Constantes `DB_PASSWORD`, `API_SECRET` | Identifiants et secrets codés en dur (*Hardcoded Credentials*) |
| `authenticateUser(username, password)` | Injection SQL par concaténation + `e.printStackTrace()` |
| `renderWelcomePage(out, userName)` | Cross-Site Scripting (XSS) réfléchi sans échappement HTML |
| `executeUserCommand(directory)` | Injection de commande OS via `Runtime.getRuntime().exec(...)` |
| `readUserFile(fileName)` | Path Traversal + bloc `catch` vide |
| `hashPasswordWeak(input)` | Algorithme de hachage cryptographique faible (`MD5`) |
| `generateResetToken()` | Générateur pseudo-aléatoire prédictible (`java.util.Random`) + variable inutilisée |

---

## 5. Configuration Docker, Jenkins et SonarQube

### 5.1 Infrastructure Docker

Les deux services s'exécutent dans des conteneurs Docker connectés au réseau bridge `devops-net` :

- **Jenkins** : conteneur `jenkins` exposé sur le port `8080` (`http://localhost:8080`)
- **SonarQube** : conteneur `sonarqube` (`sonarqube:lts-community`) exposé sur le port `9000` (`http://localhost:9000`)

### 5.2 Configuration SonarQube & Jenkins

- **Projet SonarQube** : clé et nom `TPPipeline-TMIMI-SAAD`
- **Plugin Jenkins** : `SonarQube Scanner` (`sonar`) installé dans Jenkins
- **Credential Jenkins** : `sonarqube-token` (*Secret text*) contenant le jeton généré depuis SonarQube
- **Serveur SonarQube dans Jenkins** : nommé `SonarQube`, pointant vers `http://sonarqube:9000` sur le réseau `devops-net`
- **Job Jenkins** : `SonarQubePipeLine-SaadTmimi` connecté à la branche `SonarQubePipeLine-SaadTmimi` du dépôt GitHub

### 5.3 Configuration Maven (`pom.xml`)

Le `pom.xml` déclare les propriétés et le plugin SonarQube suivants :

```xml
<properties>
    <maven.compiler.release>17</maven.compiler.release>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <junit.version>5.11.4</junit.version>
    <sonar.projectKey>TPPipeline-TMIMI-SAAD</sonar.projectKey>
    <sonar.projectName>TPPipeline-TMIMI-SAAD</sonar.projectName>
</properties>
```

Avec le plugin `org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922`.

---

## 6. Pipeline CI/CD (`Jenkinsfile`)

Le fichier `Jenkinsfile` orchestre 5 étapes principales avec `Maven-3.9.11` et `MAVEN_OPTS = '-Xmx512m'` :

1. **Checkout** : récupération des sources (`checkout scm`)
2. **Build** : compilation du projet (`mvn clean compile`)
3. **Test** : exécution des 5 tests unitaires JUnit 5 (`mvn test`)
4. **SonarQube SAST** : analyse statique de sécurité via `withSonarQubeEnv('SonarQube')` et `mvn sonar:sonar -Dsonar.ws.timeout=300`
5. **Package** : génération du fichier JAR (`mvn package`)

---

## 7. Résultats et captures d'écran

### 7.1 Environnement Docker
![Conteneur Jenkins dans Docker](docs/screenshots/docker_screenshot.png)

### 7.2 Projet Java et tests unitaires JUnit 5 (5/5 réussis)
![Projet Eclipse et résultats JUnit](docs/screenshots/eclipse_screenshot.png)

### 7.3 Structure du projet
![Structure du projet](docs/screenshots/structure_projet.png)

### 7.4 Pipeline Jenkins — Vue globale & Build
![Pipeline Overview](docs/screenshots/pipeline-overview.png)
![Build Jenkins réussi](docs/screenshots/build-success.png)
![Console Output](docs/screenshots/console-output.png)

### 7.5 Pipeline `SonarQubePipeLine-SaadTmimi`
![Pipeline SonarQubePipeLine-SaadTmimi](docs/screenshots/sonarqube-pipeline-overview.png)

---

## 8. Exécution locale

```bash
mvn clean test
mvn package
```

---

**Dépôt GitHub :** https://github.com/kaonashi021/TPPipeline-TMIMI-SAAD  
**Branche :** `SonarQubePipeLine-SaadTmimi`
