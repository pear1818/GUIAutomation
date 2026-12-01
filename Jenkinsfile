pipeline {
    agent {
        label 'docker-maven' // 对应第四步设置的 Labels
    }
    stages {
        stage('Build') {
            steps {
                sh 'java -version'
                sh 'mvn -v'
            }
        }
    }
}