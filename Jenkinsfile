pipeline {
    agent any 

    tools {
        // Keeps build execution binary tools unified on your Mac node
        maven 'maven-3.9.16' 
    }

    options {
        timeout(time: 30, unit: 'MINUTES')
        timestamps()
    }

    parameters {
        choice(name: 'ENVIRONMENT', choices: ['QA', 'Staging', 'UAT'], description: 'Target environment')
    }

    stages {
        stage('Checkout Code') {
            steps {
                // Safely clones your specific project files
                git branch: 'main', url: 'https://github.com/rashmisuman2111/petStore_codeStudio'
            }
        }

        stage('Execute Automation Tests') {
            steps {
                // catchError flags failures cleanly without halting downstream visualization updates
                catchError(buildResult: 'SUCCESS', stageResult: 'FAILURE') {
                    sh "mvn clean test -Denv=${params.ENVIRONMENT} -Dmaven.test.failure.ignore=true"
                }
            }
        }

        stage('Publish Reports to Dashboard') {
            steps {
                script {
                    // Uses defensive try/catch blocks so missing plugins won't crash mail delivery
                    try {
                        if (fileExists('reports/index.html')) {
                            echo "📊 Publishing Extent Report to Jenkins Left Sidebar Menu..."
                            publishHTML(target: [
                                allowMissing          : false,
                                alwaysLinkToLastBuild : true,
                                keepAll               : true,
                                reportDir             : 'reports',
                                reportFiles           : 'index.html',
                                reportName            : 'Extent Report Dashboard'
                            ])
                        } else {
                            echo "⚠️ Warning: 'reports/index.html' target structure not found."
                        }
                    } catch (Exception e) {
                        echo "⚠️ Dashboard HTML Publisher plugin is missing or uninstalled: ${e.getMessage()}"
                    }
                }
            }
        }
    }

    post {
        always {
            script {
                // Pinpoint the raw paths for unzipped standalone file transfers
                def reportFile = fileExists('reports/index.html') ? 'reports/index.html' : ''
                
                // Formats the attachment list as an unzipped configuration string
                echo "📋 Staging raw email attachments: ${reportFile}"

                try {
                    echo "🚀 Route A: Triggering Extended E-mail Plugin..."
                    emailext (
                        to: 'rashmisuman2111@gmail.com, rashmisuman47@gmail.com',
                        subject: "Build ${currentBuild.currentResult}: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                        body: """
                        <html>
                        <body style="font-family: Arial, sans-serif; padding: 20px; line-height: 1.6; color: #333;">
                            <div style="max-width: 600px; margin: 0 auto; border: 1px solid #e0e0e0; border-radius: 8px; padding: 25px; background-color: #fafafa;">
                                <h2 style="color: #2c3e50; border-bottom: 2px solid #34495e; padding-bottom: 10px; margin-top: 0;">QA Automation Run Summary</h2>
                                <p>The automated API testing suite has finished executing on your Mac node.</p>
                                <table style="width: 100%; border-collapse: collapse; margin: 15px 0;">
                                    <tr><td style="padding: 6px 0; font-weight: bold; width: 40%;">Project Name:</td><td>${env.JOB_NAME}</td></tr>
                                    <tr><td style="padding: 6px 0; font-weight: bold;">Build Number:</td><td>#${env.BUILD_NUMBER}</td></tr>
                                    <tr><td style="padding: 6px 0; font-weight: bold;">Execution Status:</td>
                                        <td><span style="font-weight: bold; color: ${currentBuild.currentResult == 'SUCCESS' ? '#27ae60' : '#c0392b'};">${currentBuild.currentResult}</span></td>
                                    </tr>
                                    <tr><td style="padding: 6px 0; font-weight: bold;">Target Environment:</td><td>${params.ENVIRONMENT}</td></tr>
                                </table>
                                <br/>
                                <div style="background-color: #f1f2f6; border-left: 4px solid #2980b9; padding: 15px; border-radius: 4px;">
                                    <strong>📊 Interactive Dashboard Access:</strong><br/>
                                    <a href="${env.BUILD_URL}Extent_20Report_20Dashboard/" style="color: #2980b9; font-weight: bold; text-decoration: none; display: inline-block; margin-top: 5px;">👉 Click Here to Open Extent Report in Jenkins</a>
                                </div>
                                <br/>
                                <p style="font-size: 13px; color: #7f8c8d; margin-bottom: 0;"><i>Note: The standalone, raw <b>index.html</b> report file has been attached below. You can download and click it open natively.</i></p>
                            </div>
                        </body>
                        </html>
                        """,
                        mimeType: 'text/html',
                        attachmentsPattern: reportFile,
                        attachLog: true, // Automatically includes your console log trace block
                        recipientProviders: [[$class: 'DevelopersRecipientProvider'], [$class: 'CulpritsRecipientProvider']]
                    )
                    echo "✅ Email notification with standalone file attachments successfully sent."
                } catch (Exception e) {
                    echo "⚠️ Extended Mailer failed fallback: ${e.getMessage()}. Dispatching via core engine..."
                    mail (
                        to: 'rashmisuman2111@gmail.com'
                        subject: "Automation Status Fallback - Build #${env.BUILD_NUMBER}",
                        body: "Hello,\n\nYour RestAssured test suite has finished running.\n\nStatus: ${currentBuild.currentResult}\nEnvironment: ${params.ENVIRONMENT}\n\nReview metrics here: ${env.BUILD_URL}"
                    )
                }
            }
            echo "🧹 Cleaning up execution workspace directory now..."
            cleanWs() 
        }
    }
}
