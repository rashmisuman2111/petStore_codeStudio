pipeline {
    agent any 

    parameters {
        choice(name: 'ENVIRONMENT', choices: ['QA', 'Staging', 'UAT'], description: 'Target environment')
    }

    stages {
        stage('Checkout Code') {
            steps {
                // FIXED: Now accurately targets your specific repository
                git branch: 'main', url: 'https://github.com/rashmisuman2111/petStore_codeStudio'
            }
        }

        stage('Execute Automation Tests') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    sh "mvn test -Denv=${params.ENVIRONMENT}"
                }
            }
        }

        stage('Zip Test Reports') {
            steps {
                echo "Zipping the Extent HTML report folder for email attachment..."
                // FIXED: Configured to look into your exact 'reports' output directory
                zip zipFile: 'Automation_Test_Report.zip', dir: 'reports', archive: false
            }
        }
    }

    post {
        always {
            emailext (
                subject: "Automation Test Execution Status: ${currentBuild.currentResult} - Job: ${env.JOB_NAME} [Build #${env.BUILD_NUMBER}]",
                body: """<h3>QA Automation Execution Summary</h3>
                         <p>The automated test suite has finished running.</p>
                         <ul>
                            <li><b>Job Name:</b> ${env.JOB_NAME}</li>
                            <li><b>Build Number:</b> #${env.BUILD_NUMBER}</li>
                            <li><b>Execution Status:</b> ${currentBuild.currentResult}</li>
                            <li><b>Target Environment:</b> ${params.ENVIRONMENT}</li>
                         </ul>
                         <p>The Extent Report zip archive has been attached to this email.</p>
                         <p>Build history details: <a href="${env.BUILD_URL}">${env.BUILD_URL}</a></p>
                         <br/>
                         <p>Regards,<br/>QA Automation Team</p>""",
                mimeType: 'text/html',
                attachmentsPattern: 'Automation_Test_Report.zip',
                to: 'rashmisuman2111@gmail.com' 
            )
            echo "Cleaning up workspace..."
            cleanWs() 
        }
    }
}
