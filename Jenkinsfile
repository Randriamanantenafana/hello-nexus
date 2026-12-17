pipeline {
  agent { label 'linux-maven' }
  tools { maven 'Maven-3.10.3' }
  options { disableConcurrentBuilds() }
  environment {
    NEXUS_URL = 'http://nexus:8081'
  }
  stages {
    stage('Preflight') {
      steps {
        sh 'java -version && mvn -version'
      }
    }
    stage('Build & Test') {
      steps {
        withCredentials([usernamePassword(
          credentialsId: 'nexus-ci',
          usernameVariable: 'NEXUS_USER',
          passwordVariable: 'NEXUS_PASSWORD'
        )]) {
          sh 'mvn -B -s settings.xml clean verify'
        }
      }
    }
    stage('Publish to Nexus') {
      steps {
        withCredentials([usernamePassword(
          credentialsId: 'nexus-ci',
          usernameVariable: 'NEXUS_USER',
          passwordVariable: 'NEXUS_PASSWORD'
        )]) {
          sh 'mvn -B -s settings.xml deploy'
        }
      }
    }
  }
  post {
    always {
      junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
    }
    success {
      archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
    }
  }
}
