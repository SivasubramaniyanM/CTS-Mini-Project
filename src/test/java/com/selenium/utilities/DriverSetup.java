
package com.selenium.utilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import java.time.Duration;

public class DriverSetup {

    private static WebDriver driver;

    public static WebDriver getDriver(String browser) {
        String browserType = browser;
        if (driver == null) {

            switch (browserType.toLowerCase()) {
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                case "edge":

                    System.setProperty("webdriver.edge.driver",
                          "C:\\Users\\2497773\\Downloads\\edgedriver_win64\\msedgedriver.exe");

                            driver = new EdgeDriver();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid browser");
            }

            driver.manage().deleteAllCookies();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }

            return driver;

    }

    public static void closeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}


