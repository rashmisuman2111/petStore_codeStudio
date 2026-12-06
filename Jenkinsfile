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
                    // Redirects test execution console streams cleanly into a dedicated run log
                    sh "mvn test -Denv=${params.ENVIRONMENT} -Dmaven.test.failure.ignore=true > automation_execution.log 2>&1"
                }
            }
        }

        stage('Publish Reports & Logs to Dashboard') {
            steps {
                script {
                    try {
                        if (fileExists('reports/index.html')) {
                            echo "📊 Publishing Extent Report to Jenkins Dashboard..."
                            publishHTML(target: [
                                allowMissing          : false,
                                alwaysLinkToLastBuild : true,
                                keepAll               : true,
                                reportDir             : 'reports',
                                reportFiles           : 'index.html',
                                reportName            : 'Extent Report Dashboard'
                            ])
                        }
                    } catch (Exception e) {
                        echo "⚠️ Dashboard HTML Publisher plugin warning: ${e.getMessage()}"
                    }

                    try {
                        if (fileExists('automation_execution.log')) {
                            echo "📝 Publishing Execution Logs to Jenkins Dashboard..."
                            sh "mkdir -p web_logs && cp automation_execution.log web_logs/execution_log.txt"
                            publishHTML(target: [
                                allowMissing          : false,
                                alwaysLinkToLastBuild : true,
                                keepAll               : true,
                                reportDir             : 'web_logs',
                                reportFiles           : 'execution_log.txt',
                                reportName            : 'Automation Run Logs'
                            ])
                        }
                    } catch (Exception e) {
                        echo "⚠️ Dashboard Log Publisher skipped: ${e.getMessage()}"
                    }
                }
            }
        }
    }

    post {
        always {
            script {
                // Pinpoint the raw files *before* workspace cleanup runs
                def reportFile = fileExists('reports/index.html') ? 'reports/index.html' : ''
                def logFile = fileExists('automation_execution.log') ? 'automation_execution.log' : ''
                def attachmentsList = [reportFile, logFile].findAll { it != '' }.join(',')
                
                echo "📋 Staging raw attachments to keep them safe: ${attachmentsList}"

                try {
                    echo "🚀 Route A: Triggering Extended E-mail Plugin..."
                    emailext (
                        subject: "Automation Test Run Status: ${currentBuild.currentResult} [Build #${env.BUILD_NUMBER}]",
                        body: """
                        <html>
                        <body style="font-family: Arial, sans-serif; padding: 20px;">
                            <h2 style="color: #2c3e50;">QA Automation Execution Summary</h2>
                            <p>The automated test suite has finished running on your Mac.</p>
                            <ul>
                                <li><b>Job Identity:</b> ${env.JOB_NAME}</li>
                                <li><b>Build Number:</b> #${env.BUILD_NUMBER}</li>
                                <li><b>Execution Status:</b> <span style="color: ${currentBuild.currentResult == 'SUCCESS' ? 'green' : 'red'};"><b>${currentBuild.currentResult}</b></span></li>
                                <li><b>Target Environment:</b> ${params.ENVIRONMENT}</li>
                            </ul>
                            <br/>
                            <p><i>Note: The raw <b>index.html</b> report and <b>automation_execution.log</b> text file are attached below. You can download and click them open natively without extracting any zip archives.</i></p>
                            <p>Regards,<br/>QA Automation Team</p>
                        </body>
                        </html>
                        """,
                        mimeType: 'text/html',
                        attachmentsPattern: attachmentsList,
                        to: 'rashmisuman2111@gmail.com, rashmisuman47@gmail.com',
                        recipientProviders: [[$class: 'DevelopersRecipientProvider'], [$class: 'CulpritsRecipientProvider']]
                    )
                    echo "✅ Email notification sent cleanly."
                } catch (Exception e) {
                    echo "⚠️ Extended Mailer failed fallback: ${e.getMessage()}"
                    mail (
                        to: 'rashmisuman2111@gmail.com, rashmisuman47@gmail.com',
                        subject: "Automation Status Fallback - Build #${env.BUILD_NUMBER}",
                        body: "Hello,\n\nYour RestAssured test suite has finished running.\n\nStatus: ${currentBuild.currentResult}\nEnvironment: ${params.ENVIRONMENT}\n\nReview metrics here: ${env.BUILD_URL}"
                    )
                }
            }
        }
        cleanup {
            // FIXED: Wipes the workspace ONLY after all post actions, uploads, and email transmissions are 100% completed
            echo "🧹 Safely cleaning up execution workspace directory now..."
            cleanWs()
        }
    }
}
