ppeline{
   agent none
   parameters {
    string(
        name: 'TEST_BRANCH_NAME',
        defaultValue: 'master',
        description: 'Ветка репозитория с автотестами'
    )
   }
   stages {

      stage ("run api test"){
          agent any
          tools {
                 maven "maven jenkins"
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
   }
post {
   always {
      node ('built-in'){
         cleanWs()
         script {
            unstash 'allure-api'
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