pipeline {
    agent any

    tools {
        maven 'Maven-3.9.11'
    }

    environment {
        MAVEN_OPTS = '-Xmx512m'
    }

    stages {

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

        stage('SonarQube SAST') {
            steps {
                echo 'Analyse statique de securite (SAST) avec SonarQube'
                withSonarQubeEnv('SonarQube') {
                    sh 'mvn sonar:sonar -Dsonar.ws.timeout=300'
                }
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
            echo 'Pipeline et analyse SonarQube executes avec succes !'
        }
        failure {
            echo 'Echec du pipeline !'
        }
    }
}
