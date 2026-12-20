# TP DevOps — Intégration Slack avec Jenkins Pipeline

**Réalisé par :** Saad TMIMI  
**Établissement :** EMSI — École Marocaine des Sciences de l'Ingénieur  
**Module :** DevOps  
**Professeur :** M. Kouissi Mohamed  
**Année universitaire :** 2026–2027  
**Branche :** `SlackPipeLine-SaadTmimi`

---

## 1. Présentation du TP

Ce travail pratique s'inscrit dans la continuité du module DevOps et porte sur l'**intégration de Slack avec un pipeline CI/CD Jenkins**. À partir du projet Java Maven existant `TPPipeline-TMIMI-SAAD` (application de calculatrice testée avec JUnit 5), une nouvelle branche dédiée `SlackPipeLine-SaadTmimi` a été créée afin d'ajouter l'envoi automatique de notifications Slack en temps réel à chaque étape clé du cycle de build.

## 2. Objectifs

- Créer une branche Git dédiée `SlackPipeLine-SaadTmimi` sans altérer la branche `main` ni les travaux précédents.
- Installer et configurer le plugin **Slack Notification** dans Jenkins.
- Mettre en place un Workspace Slack, un canal dédié `#jenkins-ci` et une application Slack (`Jenkins CI`) avec un Bot Token sécurisé.
- Stocker le token Slack dans les **Credentials Jenkins** (`Secret text`) sans exposer aucun secret dans le code source.
- Adapter le `Jenkinsfile` (Declarative Pipeline) pour envoyer des notifications de **démarrage**, de **succès** et d'**échec**.
- Valider le pipeline par des exécutions réelles (scénario nominal et scénario d'échec contrôlé).

## 3. Technologies utilisées

| Technologie / Outil | Rôle dans le TP |
|---|---|
| **Java 17** | Langage de programmation de l'application (`Calculatrice`) |
| **Maven 3.9.11** | Gestion des dépendances, compilation, tests et packaging JAR |
| **JUnit 5 (5.11.4)** | Framework de tests unitaires (5 tests) |
| **Git & GitHub** | Gestion de versions et hébergement du dépôt (`SlackPipeLine-SaadTmimi`) |
| **Docker** | Conteneurisation de l'instance Jenkins (`jenkins` / `myjenkins`) |
| **Jenkins 2.528.2** | Orchestration du pipeline CI/CD |
| **Slack Notification Plugin** | Envoi des messages depuis Jenkins vers Slack (`slackSend`) |
| **Slack (App `Jenkins CI`)** | Plateforme de messagerie recevant les alertes du pipeline |

## 4. Architecture du pipeline

```text
[Branche Git: SlackPipeLine-SaadTmimi]
                 │
                 ▼
       [Job Jenkins Pipeline]
                 │
   ┌─────────────┴──────────────────────────────────────────┐
   │ 1. Notification Démarrage  ──▶ Slack (#jenkins-ci)     │
   │ 2. Checkout                ──▶ Récupération du code    │
   │ 3. Build                   ──▶ mvn clean compile       │
   │ 4. Test                    ──▶ mvn test (JUnit 5)      │
   │ 5. Package                 ──▶ mvn package (.jar)      │
   └─────────────┬──────────────────────────────────────────┘
                 │
        ┌────────┴────────┐
        ▼                 ▼
   [Succès]            [Échec]
        │                 │
        ▼                 ▼
  Slack (#jenkins-ci)  Slack (#jenkins-ci)
  (Statut: SUCCESS)    (Statut: FAILURE)
```

## 5. Prérequis

- Docker installé et conteneur `jenkins` démarré (ports `8080` et `50000`).
- Outil Maven configuré dans Jenkins sous le nom `Maven-3.9.11` et JDK 17.
- Plugin Jenkins **Slack Notification** (`slack`) installé.
- Compte Slack avec un Workspace actif et les droits pour créer une application Slack.

## 6. Configuration de Jenkins

1. **Installation du plugin Slack** dans le conteneur Jenkins (`jenkins-plugin-cli --plugins slack`) suivie d'un redémarrage du conteneur.
2. **Création d'un job dédié** `SlackPipeLine-SaadTmimi` (type **Pipeline**, *Pipeline script from SCM*) pointant sur la branche `*/SlackPipeLine-SaadTmimi` et le script `Jenkinsfile`, afin de préserver le job précédent `TPPipeline-TMIMI-SAAD`.
3. **Configuration globale Slack** dans **Manage Jenkins → System → Slack** :
   - **Workspace** : `slackpipeline-2vu9544`
   - **Credential** : `slack-token`
   - **Default channel / member id** : `#jenkins-ci`
   - **Custom slack app bot user** : activé (`true`)
   - Vérification via **Test Connection** → `Success`.

## 7. Configuration de Slack

1. Création du canal public **`#jenkins-ci`** dans le workspace `SlackPipeLine-SaadTmimi`.
2. Création de l'application Slack **`Jenkins CI`** sur `api.slack.com/apps`.
3. Attribution des **Bot Token Scopes** dans **OAuth & Permissions** :
   - `chat:write`
   - `chat:write.customize`
4. Installation de l'application dans le workspace et génération du **Bot User OAuth Token** (`xoxb-...`).
5. Invitation du bot dans le canal cible avec la commande `/invite @Jenkins CI`.

## 8. Configuration des credentials

Le token Slack n'est jamais inscrit dans le `Jenkinsfile` ni versionné dans Git. Il est enregistré de manière sécurisée dans Jenkins sous **Manage Jenkins → Credentials → System → Global credentials** :

- **Kind** : `Secret text`
- **Scope** : `Global`
- **ID** : `slack-token`
- **Description** : `Slack Bot Token`
- **Secret** : Bot User OAuth Token (`xoxb-...`) saisi directement dans l'interface Jenkins.

## 9. Explication des étapes du Jenkinsfile

Le fichier `Jenkinsfile` utilise la syntaxe **Declarative Pipeline** avec l'outil `Maven-3.9.11` :

- **`Notification Démarrage`** : envoie un message Slack bleu (`#439FE0`) via `slackSend` dès le lancement du build avec le nom du projet, le job, le numéro de build, la branche Git, le statut `EN COURS` et le lien Jenkins.
- **`Checkout`** : récupère le code source de la branche via `checkout scm`.
- **`Build`** : compile le projet avec `sh 'mvn clean compile'`.
- **`Test`** : exécute les 5 tests unitaires JUnit 5 avec `sh 'mvn test'`.
- **`Package`** : génère l'archive JAR dans `target/` avec `sh 'mvn package'`.
- **Bloc `post`** :
  - `success` : envoie une notification Slack verte (`good`) avec le statut `SUCCESS`.
  - `failure` : envoie une notification Slack rouge (`danger`) avec le statut `FAILURE`.

## 10. Exécution du pipeline

Deux scénarios réels ont été exécutés sur le job `SlackPipeLine-SaadTmimi` :

1. **Exécution nominale (Build #3)** :
   - Exécution complète des étapes `Notification Démarrage`, `Checkout`, `Build`, `Test`, `Package` et `Post Actions`.
   - Statut final : `Finished: SUCCESS` (durée : `1 mn 29 s`).
2. **Test d'échec contrôlé et réversible (Build #4)** :
   - Simulation temporaire d'un code de retour d'erreur (`mvn test && exit 1`) à l'étape `Test` sur une copie isolée, sans altérer le code source Java.
   - L'étape `Package` a été ignorée (`Skipped`) et le bloc `post { failure }` a envoyé la notification d'échec sur Slack (`Finished: FAILURE`, durée : `27 s`), puis la modification temporaire a été annulée.

## 11. Résultats obtenus

| Indicateur | Build #3 (Nominal) | Build #4 (Échec contrôlé) |
|---|---|---|
| **Statut Jenkins** | `SUCCESS` | `FAILURE` |
| **Compilation Maven** | `BUILD SUCCESS` | `BUILD SUCCESS` |
| **Tests unitaires JUnit 5** | 5 exécutés, 0 échec, 0 erreur | 5 exécutés, puis arrêt contrôlé (`exit 1`) |
| **Package JAR** | `TPPipeline-TMIMI-SAAD-1.0-SNAPSHOT.jar` généré | Ignoré (`Skipped`) |
| **Notification Slack Démarrage** | Reçue dans `#jenkins-ci` | Reçue dans `#jenkins-ci` |
| **Notification Slack Finale** | `✅ Pipeline SUCCÈS` reçue | `❌ Pipeline ÉCHEC` reçue |

## 12. Captures d'écran

### 12.1 Vue générale du job Jenkins
![Job Jenkins SlackPipeLine-SaadTmimi](screenshots/jenkins-pipeline.png)

### 12.2 Étapes du pipeline (Pipeline Overview — Succès)
![Pipeline Overview Succès](screenshots/pipeline-overview.png)

### 12.3 Résultat du Build #3 réussi
![Build Jenkins réussi](screenshots/pipeline-success.png)

### 12.4 Sortie console — Tests Maven et BUILD SUCCESS
![Résultats tests Maven et BUILD SUCCESS](screenshots/maven-tests.png)

### 12.5 Sortie console — Post Actions et notification Slack
![Console Post Actions Slack](screenshots/console-post-actions.png)

### 12.6 Test d'échec contrôlé (Build #4 — Pipeline Overview)
![Pipeline Overview Échec contrôlé](screenshots/pipeline-failure.png)

### 12.7 Notifications Slack de démarrage et de succès dans `#jenkins-ci`
![Notifications Slack démarrage et succès](screenshots/slack-start-success.png)

### 12.8 Notifications Slack de démarrage et d'échec dans `#jenkins-ci`
![Notifications Slack démarrage et échec](screenshots/slack-failure.png)

## 13. Conclusion

Ce TP a permis de mettre en place une intégration complète et sécurisée entre Jenkins et Slack sur la branche `SlackPipeLine-SaadTmimi`. L'utilisation d'une application Slack dédiée, du stockage sécurisé du token dans les Credentials Jenkins et du bloc `post` dans le `Jenkinsfile` garantit une remontée d'information fiable et immédiate à l'équipe dès le démarrage, la réussite ou l'échec d'un pipeline CI/CD.
