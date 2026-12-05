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

               // 发送测试报告邮件（需要安装 Email Extension Plugin 并配置 SMTP）
               emailext (
                   subject: "【${currentBuild.currentResult}】${env.JOB_NAME} #${env.BUILD_NUMBER} 测试报告",
                   body: """
                       <p>构建结果：<b>${currentBuild.currentResult}</b></p>
                       <p>项目：${env.JOB_NAME}　构建号：${env.BUILD_NUMBER}</p>
                       <p>控制台输出：<a href="${env.BUILD_URL}">${env.BUILD_URL}</a></p>
                       <p>Allure 报告：<a href="${env.BUILD_URL}allure/">${env.BUILD_URL}allure/</a></p>
                       <p>Cucumber / JUnit 报告见附件。</p>
                   """.stripIndent(),
                   to: 'pear1818@sina.com',
                   mimeType: 'text/html',
                   attachmentsPattern: 'target/cucumber-report.html,target/surefire-reports/*.xml'
               )
           }
           success {
               echo '所有测试通过！'
           }
           failure {
               echo '存在失败的测试用例，请检查控制台输出或测试报告。'
           }
       }
}