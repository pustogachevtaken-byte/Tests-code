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
      stage ("run ui test"){
      agent any
       tools {
                       maven "maven jenkins"
                   }
                when {
                                expression { return params.ui }
                             }
                steps {
                    sh "mvn clean -Dtest=UiTest verify"
                }
                post {
                   always {
                        stash name: 'allure-ui', includes: 'target/allure-results/**', allowEmpty: true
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
            unstash 'allure-ui'
            }
         }
         allure ([
            reportBuildPolicy: 'ALWAYS', results: [[path: 'target/allure-results']]
         ])
      }
   }
 success {
            echo 'Автотесты прошли успешно! Запускаем выкатку на Прод...'
            build job: 'Pipe-3-Prod', wait: false
        }
}

}