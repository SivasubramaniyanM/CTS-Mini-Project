
package com.selenium.tests;
import com.selenium.objectRepositories.*;
import com.selenium.utilities.DriverSetup;
import com.selenium.utilities.ExcelReader;
import com.selenium.utilities.ExtentReportManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class TestMain {

    WebDriver driver;

    LandingPage lp;
    SearchPage sp;
    RhapsodyHomePage rhp;
    FilterPage fp;

    @BeforeMethod
    @Parameters("browser")
    public void setup(String browser) {

        System.out.println("Running on browser: " + browser);

        driver = DriverSetup.getDriver(browser);

        driver.get("https://www.royalcaribbean.com/alaska-cruises");

        lp = new LandingPage(driver);//it will call the landing page and then set driver for landing
        sp = new SearchPage(driver);//like that only all will execute
        rhp = new RhapsodyHomePage(driver);
        fp = new FilterPage(driver);
    }



    @Test
    public void test_cruise_dates_filter() {

        // Initialize Report
        ExtentReportManager.initReport();

        ExtentReportManager.test =
                ExtentReportManager.extent.createTest("test_cruise_dates_filter");//new test entry

        ExtentReportManager.test.info("Opening search page");//Adds log in report

        lp.openSearchPage();

        String ship = ExcelReader.getData("Ship");

        ExtentReportManager.test.info("Searching ship: " + ship);//add log again

        sp.searchRhapsody(ship);
        rhp.clickBookNow();

        ExtentReportManager.test.info("Applying filters");//add Log again

        //  STEP ORDER FIXED
        fp.applyDestination();       // 1
        fp.applyCruiseDates();       // 2
        fp.applyDeparturePort();     // 3

        // IMPORTANT FOR NEW UI
        fp.clickSearchCruises();     // 4

        try {
            Thread.sleep(1000);      // small buffer
        } catch (Exception e) {
            e.printStackTrace();
        }

        fp.sortByLowestPrice();      // 5
        fp.applyNights();            // 6
        fp.printResultCount();       // 7

        ExtentReportManager.test.pass("Test Passed Successfully");
    }

    @AfterMethod
    public void tearDown() {

        if (ExtentReportManager.extent != null) {
            ExtentReportManager.extent.flush(); //flush() means save the report in the file
        }
        DriverSetup.closeDriver();
    }
}


