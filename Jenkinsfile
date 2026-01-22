pipeline {
    agent any
    tools {
        maven 'maven3' // 使用刚才在 Tools 里配置的名字
    }
    environment {
        AWS_ACCOUNT_ID = '996099991451'
        AWS_REGION     = 'us-east-1'
        IMAGE_NAME     = 'retailer-rewards'
        REPO_URI       = "${AWS_ACCOUNT_ID}.dkr.ecr.${AWS_REGION}.amazonaws.com/${IMAGE_NAME}"
    }
    stages {
        stage('Checkout') {
            steps {
                checkout scm // 自动从 Git 拉取
            }
        }
        stage('Build jar') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }
        stage('Build Docker Image') {
            steps {
                sh "docker build -t ${IMAGE_NAME} ."
                sh "docker tag ${IMAGE_NAME}:latest ${REPO_URI}:latest"
            }
        }
        stage('Push to ECR') {
            steps {
                withAWS(credentials: 'aws-credentials-id', region: "${AWS_REGION}") {
                    sh "aws ecr get-login-password --region ${AWS_REGION} | docker login --username AWS --password-stdin ${REPO_URI}"
                    sh "docker push ${REPO_URI}:latest"
                }
            }
        }
        stage('Deploy') {
            steps {
                withAWS(credentials: 'aws-credentials-id', region: "${AWS_REGION}") {
                    sh "aws ecs update-service --cluster rewards-cluster --service rewards-service --force-new-deployment"
                }
            }
        }
    }
}