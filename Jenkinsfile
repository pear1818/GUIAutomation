pipeline {
    agent {
            label 'docker-maven' // 对应第四步设置的 Labels
    }

    stages {
        stage('Run Tests') {
            steps {
                sh 'java -version'
                sh 'mvn -v'
                echo '执行测试用例...'
                // 使用 -B 开启批处理模式，避免在 CI 环境中卡住
                sh 'mvn clean test -B'
            }
        }
    }

    post {
           always {
               // 收集 JUnit 报告
               junit testResults: '**/target/surefire-reports/*.xml', allowEmptyResults: true

               // 生成 Allure 可视化报告
               allure([
                   results: [[path: 'target/allure-results']],
                   reportBuildPolicy: 'ALWAYS',   // 即使构建失败也生成报告
                   // 如果 Global Tool 里配了多个，指定用哪个
                   // properties: [tool(name: 'allure-commandline')]
               ])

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