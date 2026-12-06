pipeline{
   agent none
   parameters {
    booleanParam(defaultValue: true, description: 'run api tests', name: 'api')
    booleanParam(defaultValue: false, description: 'run ui tests', name: 'ui')
    string(
        name: 'TEST_BRANCH',
        defaultValue: 'master',
        description: 'Ветка репозитория с автотестами'
    )
   }
   stages {
      stage ('run parallel') {
       parallel {
      stage ("run api test"){
          agent any
          tools {
                 maven "maven jenkins"
             }
          when {
             expression { return params.api }
          }
          steps {
              sh "mvn clean -Dtest=CalculatorApiTest verify"
          }
          post {
             always {
                  stash name: 'allure-api', includes: 'target/allure-results/**', allowEmpty: true
             }
          }
      }
      stage ("run ui chrome"){
      agent any
       tools {
                       maven "maven jenkins"
                   }
                when {
                                expression { return params.ui }
                             }
                steps {
                    sh "mvn clean -Dtest=UiTest -Dbrowser=chrome verify"
                }
                post {
                   always {
                        stash name: 'allure-ui-chrome', includes: 'target/allure-results/**', allowEmpty: true
                   }
                }
      }
       stage('run ui edge') {
                          agent any
                          tools {
                              maven 'maven jenkins'
                          }
                          when {
                              expression { return params.ui }
                          }
                          steps {
                              sh 'mvn clean -Dtest=UiTest -Dbrowser=edge verify'
                          }
                          post {
                              always {
                                  stash name: 'allure-ui-edge', includes: 'target/allure-results/**', allowEmpty: true
                              }
                          }
                      }
      }
      }
   }
post {
   always {
      node ('built-in'){
         cleanWs()
         script {
            if (params.api){
            unstash 'allure-api'
         }
            if (params.ui){
            unstash 'allure-ui-chrome'
            unstash 'allure-ui-edge'
            }
         }
         allure ([
            reportBuildPolicy: 'ALWAYS', results: [[path: 'target/allure-results']]
         ])
          withCredentials([
                             string(credentialsId: 'TG_BOT_TOKEN', variable: 'BOT_TOKEN'),
                             string(credentialsId: 'TG_CHAT_ID', variable: 'CHAT_ID')
                         ]) {
                             script {
                                 def status = currentBuild.currentResult
                                 def icon = (status == 'SUCCESS') ? '✅' : '❌'
def tgUrl = "https://" + "api.telegram.org/bot\${BOT_TOKEN}/sendMessage"
sh """
    curl -s -X POST "${tgUrl}" \
         -d "chat_id=\${CHAT_ID}" \
         -d "text=${icon} *Сборка:* ${env.JOB_NAME} #${env.BUILD_NUMBER}%0A*Статус:* ${status}%0A*Ветка:* ${params.TEST_BRANCH}%0A*Allure:* ${env.BUILD_URL}allure" \
         -d "parse_mode=Markdown"
"""
                             }
                             }
      }
   }
 success {
            echo 'Автотесты прошли успешно! Запускаем выкатку на Прод...'
            build job: 'Pipe-3-Prod', wait: false
        }
}

}