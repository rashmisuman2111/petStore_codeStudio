package api.utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListenerClass implements ITestListener {

    ExtentSparkReporter htmlReporter; // User interface / look & feel of the report
    ExtentReports reports;            // Common information
    ExtentTest test;                  // Entries for test
    
    public void configureReport() {
        // FIXED: Using static 'index.html' so it perfectly matches the Jenkinsfile tracking expectations
        String reportName = "index.html";
        
        // FIXED: Using File.separator to guarantee cross-platform compatibility across Windows and Mac nodes cleanly
        String reportFilePath = System.getProperty("user.dir") + File.separator + "reports" + File.separator + reportName;
        
        System.out.println("=== [INFRASTRUCTURE] Generating Extent Report at: " + reportFilePath + " ===");
        
        htmlReporter = new ExtentSparkReporter(reportFilePath);
        reports = new ExtentReports();
        reports.attachReporter(htmlReporter);
        
        // Add system information / environment info to reports
        reports.setSystemInfo("Machine:", "testpc1");
        reports.setSystemInfo("OS", "macOS MacBook Air");
        reports.setSystemInfo("User Name:", "Rashmi Suman");
        
        // Configuration to change look and feel of report
        htmlReporter.config().setDocumentTitle("PetStore Automation Execution Report");
        htmlReporter.config().setReportName("API Test Suite Run Results");
        htmlReporter.config().setTheme(Theme.DARK);
    }

    // OnStart method is called when any Test starts.
    public void onStart(ITestContext Result) {        
        configureReport();
        System.out.println("On Start method invoked....");          
    }    

    // onFinish method is called after all Tests are executed
    public void onFinish(ITestContext Result) {        
        System.out.println("On Finished method invoked....");      
        if (reports != null) {
            reports.flush(); // Mandatory call to ensure data blocks are flushed cleanly onto the disk filesystem
            System.out.println("=== [INFRASTRUCTURE] Extent Report bytes flushed successfully ===");
        }
    }        

    // When Test case gets failed, this method is called.
    public void onTestFailure(ITestResult Result) {        
        System.out.println("Name of test method failed:" + Result.getName());          
        test = reports.createTest(Result.getName()); // Create entry in html report
        test.log(Status.FAIL, MarkupHelper.createLabel("Name of the failed test case is: " + Result.getName(), ExtentColor.RED));
        test.log(Status.FAIL, Result.getThrowable()); 
    }        

    // When Test case gets Skipped, this method is called.
    public void onTestSkipped(ITestResult Result) {        
        System.out.println("Name of test method skipped:" + Result.getName());          
        test = reports.createTest(Result.getName());
        test.log(Status.SKIP, MarkupHelper.createLabel("Name of the skip test case is: " + Result.getName(), ExtentColor.YELLOW));
    }            

    // When Test case gets Started, this method is called.
    public void onTestStart(ITestResult Result) {        
        System.out.println("Name of test method started:" + Result.getName());          
    }        

    // When Test case gets passed, this method is called.
    public void onTestSuccess(ITestResult Result) {        
        System.out.println("Name of test method successfully executed:" + Result.getName());          
        test = reports.createTest(Result.getName());
        test.log(Status.PASS, MarkupHelper.createLabel("Name of the passed test case is: " + Result.getName(), ExtentColor.GREEN));
    }        

    public void onTestFailedButWithinSuccessPercentage(ITestResult Result) {        
    }        
}
