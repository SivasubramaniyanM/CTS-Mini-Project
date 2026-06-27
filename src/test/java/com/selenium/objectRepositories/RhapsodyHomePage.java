
package com.selenium.objectRepositories;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RhapsodyHomePage {

    WebDriver driver;
    WebDriverWait wait;

    //Constructor
    public RhapsodyHomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    //Locator using @FindBy
    @FindBy(linkText = "BOOK NOW")
    WebElement bookNowBtn;

    // Action Method
    public void clickBookNow() {

        System.out.println("=> Clicking BOOK NOW");

        // Wait for element
        wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText("BOOK NOW")));

        // Scroll to element
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", bookNowBtn);

        // Click safely
        try {
            wait.until(ExpectedConditions.elementToBeClickable(bookNowBtn));
            bookNowBtn.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", bookNowBtn);
        }

        // Wait for navigation
        wait.until(ExpectedConditions.urlContains("/cruises"));

        System.out.println("Navigated to Cruise Results Page");
    }
}