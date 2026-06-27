package com.selenium.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    public static ExtentReports extent;
    public static ExtentTest test;

    public static void initReport() {

        if (extent == null) {

            String timeStamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss")
                    .format(new Date());

            ExtentSparkReporter reporter = new ExtentSparkReporter(
                    System.getProperty("user.dir") + "\\Reports\\MyReport_" + timeStamp + ".html"
            );

            reporter.config().setDocumentTitle("Automation Report");
            reporter.config().setReportName("Royal Caribbean Testing");

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Tester", "Sivasubramaniyan");
        }
    }
}