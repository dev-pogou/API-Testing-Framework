package api.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getExtentReports(String suiteName) {

        if (extent == null) {

            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")
            );

            String reportPath = "reports/"
                    + suiteName + "_" + timestamp + ".html";

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle("API Automation Report");
            sparkReporter.config().setReportName(suiteName);

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project", "API Automation");
            extent.setSystemInfo("Framework", "Rest Assured");
            extent.setSystemInfo("Tester", "QA");

        }

        return extent;
    }
}
