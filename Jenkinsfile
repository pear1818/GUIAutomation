pipeline {
    agent {
            label 'docker-maven' // 对应第四步设置的 Labels
    }

    stages {
        stage('Run Tests') {
            steps {
                sh 'java -version'
                sh 'mvn -v'
            }

            steps {
                echo '执行测试用例...'
                // 使用 -B 开启批处理模式，避免在 CI 环境中卡住
                sh 'mvn clean test -B'
            }
        }
    }

    post {
        always {
            // 无论测试成功与否，都收集并展示 JUnit 格式的测试报告
            // Maven Surefire 插件默认将报告生成在 target/surefire-reports 目录下
            junit testResults: '**/target/surefire-reports/*.xml', allowEmptyResults: true

            // 归档测试报告以便后续查看
            archiveArtifacts artifacts: '**/target/surefire-reports/*.xml', allowEmptyArchive: true
        }
        success {
            echo '所有测试通过！'
        }
        failure {
            echo '存在失败的测试用例，请检查控制台输出或测试报告。'
        }
    }
}