pipeline {
    agent any 

    tools {
        maven 'maven-3.9.16' 
    }

    parameters {
        choice(name: 'ENVIRONMENT', choices: ['QA', 'Staging', 'UAT'], description: 'Target environment')
    }

    stages {
        stage('Checkout Code') {
            steps {
                git branch: 'main', url: 'https://github.com/rashmisuman2111/petStore_codeStudio'
            }
        }

        stage('Execute Automation Tests') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    sh "mvn test -Denv=${params.ENVIRONMENT} -Dmaven.test.failure.ignore=true"
                }
            }
        }

        stage('Zip Test Reports') {
            steps {
                script {
                    if (fileExists('reports')) {
                        echo "Zipping the Extent HTML report folder for email attachment..."
                        zip zipFile: 'Automation_Test_Report.zip', dir: 'reports', archive: false
                    } else {
                        echo "⚠️ Warning: 'reports' folder was not found."
                    }
                }
            }
        }
    }

    post {
        always {
            script {
                def attachmentPattern = fileExists('Automation_Test_Report.zip') ? '**/Automation_Test_Report.zip' : ''
                
                try {
                    echo "🚀 Step A: Attempting delivery via Extended E-mail Plugin (emailext)..."
                    emailext (
                        subject: "Automation Test Execution Status: ${currentBuild.currentResult} - Job: ${env.JOB_NAME} [Build #${env.BUILD_NUMBER}]",
                        body: """<h3>QA Automation Execution Summary</h3>
                                 <p>The automated test suite has completed execution on your Mac.</p>
                                 <ul>
                                    <li><b>Build Status:</b> ${currentBuild.currentResult}</li>
                                    <li><b>Target Environment:</b> ${params.ENVIRONMENT}</li>
                                 </ul>""",
                        mimeType: 'text/html',
                        attachmentsPattern: attachmentPattern,
                        to: 'rashmisuman2111@gmail.com',
                        // FIXED: Explicitly instructs the plugin to trigger the recipient list routing
                        recipientProviders: [[$class: 'DevelopersRecipientProvider'], [$class: 'CulpritsRecipientProvider']]
                    )
                    echo "✅ emailext step completed successfully."
                } catch (Exception e) {
                    echo "⚠️ emailext failed. Routing through fallback Native Core Mailer..."
                    mail (
                        to: 'rashmisuman2111@gmail.com',
                        subject: "Automation Status Fallback - Build #${env.BUILD_NUMBER}",
                        body: "Hello,\n\nYour RestAssured test suite has finished running.\n\nStatus: ${currentBuild.currentResult}\nEnvironment: ${params.ENVIRONMENT}\n\nReview console history graphs here: ${env.BUILD_URL}"
                    )
                    echo "✅ Fallback core mailer dispatched."
                }
            }
            echo "Cleaning up workspace..."
            cleanWs() 
        }
    }
}
