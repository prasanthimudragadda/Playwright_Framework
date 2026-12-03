pipeline{
    agent any
    parameters{
        choice(name: 'BROWSER', choices:['chromium', 'firefox', 'webkit'], description: 'Browsers to run tests on')
    }

    triggers{
        pollSCM('H/5 * * *')
        cron('H 2 * * *')
    }

    environment{
        PATH= "/opt/homebrew/bin:${env.PATH}"
    }

    stages{
        stage('Checkout'){
            steps{
                checkout scm
            }
        }
        stage('Run Tests'){
            steps{
                sh "mvn clean test -Dheadless=true -Dbrowser=$(params.BROWSER)"
            }
        }
    }
    post{
        always{
            junit 'target/surefire-reports/junitreports/*.xml'
                              archiveArtifacts artifacts: 'reports/**, screenshots/**', allowEmptyArchive: true
        }
    }
}