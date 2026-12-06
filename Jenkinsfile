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
                    // Added log capture redirection to generate a dedicated execution log file
                    sh "mvn test -Denv=${params.ENVIRONMENT} -Dmaven.test.failure.ignore=true > automation_execution.log 2>&1"
                }
            }
        }

        stage('Publish Reports & Logs to Dashboard') {
            steps {
                script {
                    // 1. Mount the interactive Extent Report to the Jenkins Left Sidebar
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

                    // 2. Mount the generated Console Logs file to the Jenkins Left Sidebar
                    if (fileExists('automation_execution.log')) {
                        echo "📝 Publishing Execution Logs to Jenkins Dashboard..."
                        // Copies log file to a directory to allow the HTML Publisher to serve it natively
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
                }
            }
        }
    }

    post {
        always {
            script {
                // Configures separate attachments patterns for the raw HTML report and plain text logs
                def reportFile = fileExists('reports/index.html') ? 'reports/index.html' : ''
                def logFile = fileExists('automation_execution.log') ? 'automation_execution.log' : ''
                
                // Combines multiple raw file attachments separated by commas instead of using a single .zip file
                def attachmentsList = [reportFile, logFile].findAll { it != '' }.join(',')

                try {
                    echo "🚀 Route A: Triggering Extended E-mail Plugin..."
                    emailext (
                        subject: "Automation Test Run Status: ${currentBuild.currentResult} [Build #${env.BUILD_NUMBER}]",
                        // The email body now contains hot-links pointing straight back to your local server dashboard nodes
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
                            <div style="background-color: #f8f9fa; border-left: 4px solid #007bff; padding: 15px; margin-bottom: 10px;">
                                <strong>🔗 Direct Dashboard Navigation Links:</strong><br/><br/>
                                📊 <a href="${env.BUILD_URL}Extent_20Report_20Dashboard/" style="font-weight: bold; color: #007bff; text-decoration: none;">Click Here to Open Extent Report in Jenkins</a><br/><br/>
                                📝 <a href="${env.BUILD_URL}Automation_20Run_20Logs/execution_log.txt" style="font-weight: bold; color: #28a745; text-decoration: none;">Click Here to Open Execution Run Logs in Jenkins</a>
                            </div>
                            <br/>
                            <p><i>Note: The raw <b>index.html</b> report and <b>automation_execution.log</b> text file are attached below. You can download and click them open natively.</i></p>
                            <p>Regards,<br/>QA Automation Team</p>
                        </body>
                        </html>
                        """,
                        mimeType: 'text/html',
                        attachmentsPattern: attachmentsList,
                        to: 'rashmisuman2111@gmail.com',
                        recipientProviders: [[$class: 'DevelopersRecipientProvider'], [$class: 'CulpritsRecipientProvider']]
                    )
                    echo "✅ Email notification with standalone file attachments successfully sent."
                } catch (Exception e) {
                    echo "⚠️ Extended Mailer failed. Fallback to basic email notification..."
                    mail (
                        to: 'rashmisuman2111@gmail.com',
                        subject: "Automation Status Fallback - Build #${env.BUILD_NUMBER}",
                        body: "Hello,\n\nYour RestAssured test suite has finished running.\n\nStatus: ${currentBuild.currentResult}\nEnvironment: ${params.ENVIRONMENT}\n\nReview metrics here: ${env.BUILD_URL}"
                    )
                }
            }
            echo "Cleaning up workspace..."
            cleanWs() 
        }
    }
}
