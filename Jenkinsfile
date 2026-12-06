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
                    // FIXED: Removed the command redirection (>) so your Java code runs perfectly and builds the reports folder
                    sh "mvn test -Denv=${params.ENVIRONMENT} -Dmaven.test.failure.ignore=true"
                }
            }
        }

        stage('Extract Execution Logs') {
            steps {
                script {
                    echo "Capturing console logs into a raw text file..."
                    // FIXED: Uses Jenkins' native build log engine to safely write console data without breaking your framework execution
                    def logContent = Jenkins.getInstance().getItemByFullName(env.JOB_NAME).getBuildByNumber(Integer.parseInt(env.BUILD_NUMBER)).getLog(10000).join('\n')
                    writeFile file: 'automation_execution.log', text: logContent
                }
            }
        }

        stage('Publish Reports to Dashboard') {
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
                }
            }
        }
    }

    post {
        always {
            script {
                // Pinpoint the exact raw paths for unzipped standalone file transfers
                def reportFile = fileExists('reports/index.html') ? 'reports/index.html' : ''
                def logFile = fileExists('automation_execution.log') ? 'automation_execution.log' : ''
                
                // Formats the files as an unzipped, comma-separated list
                def attachmentsList = [reportFile, logFile].findAll { it != '' }.join(',')
                echo "📋 Verified Attachments to Send: ${attachmentsList}"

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
                    echo "✅ Email notification with standalone file attachments successfully sent."
                } catch (Exception e) {
                    echo "⚠️ Extended Mailer failed fallback: ${e.getMessage()}"
                }
            }
        }
        cleanup {
            echo "🧹 Cleaning up execution workspace directory now..."
            cleanWs()
        }
    }
}
