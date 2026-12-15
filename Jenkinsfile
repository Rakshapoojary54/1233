pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps{
               checkout scm
            }
        }
        stage('Build') {
            steps {
                echo 'Compiling Java application'
                bat 'javac App.java AppTest.java'
            }
        }
        stage('Test') {
            steps {
                echo 'Executing automated tests'
                bat 'java -cp . AppTest'
            }
        }
        stage('Run Application') {
            steps {
                echo 'Running Java applivation'
                bat 'jaca -cp . App'
            }
        }
    }
    post {
        success {
            echo 'CI pipeline completed successfull'
        }
        failure {
            echo 'CI pipelined failed'
        }
    }
}
              
