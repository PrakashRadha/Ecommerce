package StepDefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.cucumber.java.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;  // Missing import
import io.cucumber.java.Before;

public class MyExtent {

    public static ExtentSparkReporter sparkReporter; 
    public static ExtentReports extent;
    public static ThreadLocal<ExtentTest> test = new ThreadLocal<>(); // Used ThreadLocal

    @Before(order = 1) 
    public void beforeAll() {
        if (extent == null) {
            sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/automationreport.html");
            sparkReporter.config().setDocumentTitle("Cucumber Report");
            sparkReporter.config().setReportName("Functional Testing");
            sparkReporter.config().setTheme(Theme.STANDARD);

            // Create object for report to fetch the common data
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Tester", "Rama");
        }
    }

    @Before(order = 2) // Added order to ensure this runs after initialization
    public void beforeScenario(Scenario scenario) {
        ExtentTest extentTest = extent.createTest(scenario.getName());
        test.set(extentTest); // Set the test in ThreadLocal
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            test.get().fail("Step failed"); // Correct method call
        } else {
            test.get().info("Step passed"); // Optional: log passed steps
        }
    }

    @After(order =1)
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            test.get().fail("Scenario failed: " + scenario.getName()); // Correct method call
        } else {
            test.get().pass("Scenario passed: " + scenario.getName()); // Correct method call
        }
       
    }
    
    @After(order =2)
    public void flushReports() {
        if (extent != null) {
            extent.flush();
        }
    }
}