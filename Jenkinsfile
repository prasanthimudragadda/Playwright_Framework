pipeline{
    agent any
    parameters{
    choice(name:'SUITE', choices:['testng.xml', 'smoke.xml'], description: 'testng.xml= full regression, smoke.xml= smoke only')
        choice(name: 'BROWSER', choices:['chromium', 'firefox', 'webkit'], description: 'Browsers to run tests on')

    }

    triggers{
        pollSCM('H/5 * * * *')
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
                sh "mvn clean test -Dheadless=true -Dbrowser=${params.BROWSER} -DsuiteXmlFile=${params.SUITE}"
            }
        }
    }
    post{
        always{
            junit 'target/surefire-reports/junitreports/*.xml'
            archiveArtifacts artifacts: 'reports/**, screenshots/**, traces/**', allowEmptyArchive: true
        }
    }
}