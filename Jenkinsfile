pipeline {
    agent any

    tools {
        maven 'Maven-3.9.11'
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
        }
        failure {
            echo 'Echec du pipeline !'
        }
    }
}
