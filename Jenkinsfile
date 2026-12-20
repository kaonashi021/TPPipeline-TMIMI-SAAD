pipeline {
    agent any

    tools {
        maven 'Maven-3.9.11'
    }

    environment {
        PROJECT_NAME = 'TPPipeline-TMIMI-SAAD'
        SLACK_CHANNEL = '#jenkins-ci'
    }

    stages {

        stage('Notification Démarrage') {
            steps {
                echo 'Envoi de la notification Slack de demarrage...'
                script {
                    def branchName = env.GIT_BRANCH ?: 'SlackPipeLine-SaadTmimi'
                    def buildLink = env.BUILD_URL ?: 'http://localhost:8080'
                    slackSend(
                        channel: env.SLACK_CHANNEL,
                        color: '#439FE0',
                        message: "🚀 *Pipeline DÉMARRÉ*\n" +
                                 "• *Projet :* ${env.PROJECT_NAME}\n" +
                                 "• *Job Jenkins :* ${env.JOB_NAME}\n" +
                                 "• *Build :* #${env.BUILD_NUMBER}\n" +
                                 "• *Branche Git :* `${branchName}`\n" +
                                 "• *Statut :* EN COURS\n" +
                                 "• *Lien Jenkins :* ${buildLink}"
                    )
                }
            }
        }

        stage('Checkout') {
            steps {
                echo 'Recuperation du code source'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compilation du projet'
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Execution des tests unitaires'
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Generation du fichier JAR'
                sh 'mvn package'
            }
        }
    }

    post {
        success {
            echo 'Pipeline execute avec succes !'
            script {
                def branchName = env.GIT_BRANCH ?: 'SlackPipeLine-SaadTmimi'
                def buildLink = env.BUILD_URL ?: 'http://localhost:8080'
                slackSend(
                    channel: env.SLACK_CHANNEL,
                    color: 'good',
                    message: "✅ *Pipeline SUCCÈS*\n" +
                             "• *Projet :* ${env.PROJECT_NAME}\n" +
                             "• *Job Jenkins :* ${env.JOB_NAME}\n" +
                             "• *Build :* #${env.BUILD_NUMBER}\n" +
                             "• *Branche Git :* `${branchName}`\n" +
                             "• *Statut :* SUCCESS\n" +
                             "• *Lien Jenkins :* ${buildLink}"
                )
            }
        }
        failure {
            echo 'Echec du pipeline !'
            script {
                def branchName = env.GIT_BRANCH ?: 'SlackPipeLine-SaadTmimi'
                def buildLink = env.BUILD_URL ?: 'http://localhost:8080'
                slackSend(
                    channel: env.SLACK_CHANNEL,
                    color: 'danger',
                    message: "❌ *Pipeline ÉCHEC*\n" +
                             "• *Projet :* ${env.PROJECT_NAME}\n" +
                             "• *Job Jenkins :* ${env.JOB_NAME}\n" +
                             "• *Build :* #${env.BUILD_NUMBER}\n" +
                             "• *Branche Git :* `${branchName}`\n" +
                             "• *Statut :* FAILURE\n" +
                             "• *Lien Jenkins :* ${buildLink}"
                )
            }
        }
    }
}
