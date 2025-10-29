package automation.SeleniumProject.CommonUtils;


import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static ExtentReports extent;
    
    public static ExtentReports getExtent() {
        if (extent == null) {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String reportPath = System.getProperty("user.dir") + "/Reports/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setReportName("Selenium Test Report");
            sparkReporter.config().setDocumentTitle("Execution Report");
            

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);	
            extent.setSystemInfo("Tester", "Kowsalya");
        }
        return extent;
    }

}
