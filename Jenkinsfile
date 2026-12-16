pipeline {
    agent any

    tools {
        jdk 'JDK25'
        maven 'Maven3'
    }

    environment {
        IMAGE_NAME = 'rohansharma05/dockerhub-java-app'
        IMAGE_TAG = 'latest'
        DOCKER_PATH = 'C:\\Users\\deeks\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn -B clean package'
            }
        }

        stage('Docker Check') {
            steps {
                bat '''
                    @echo off
                    set "PATH=%DOCKER_PATH%;%PATH%"
                    docker --version
                    docker info
                '''
            }
        }

        stage('Docker Build') {
            steps {
                bat '''
                    @echo off
                    set "PATH=%DOCKER_PATH%;%PATH%"
                    docker build -t %IMAGE_NAME%:%IMAGE_TAG% .
                '''
            }
        }

        stage('Docker Login Diagnostic') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials-new',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    powershell '''
                        $ErrorActionPreference = "Stop"

                        $env:PATH = "$env:DOCKER_PATH;$env:PATH"

                        Write-Host "Windows identity:"
                        whoami

                        Write-Host "Docker executable:"
                        where.exe docker

                        Write-Host "Username:"
                        Write-Host $env:DOCKER_USER

                        Write-Host "Token exists:"
                        Write-Host (![string]::IsNullOrWhiteSpace($env:DOCKER_TOKEN))

                        Write-Host "Token length:"
                        Write-Host $env:DOCKER_TOKEN.Length
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Diagnostic completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check the Console Output.'
        }

        always {
            echo 'Pipeline execution finished.'
        }
    }
}
