

package com.selenium.objectRepositories;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //  Locators
    @FindBy(id = "search-bar-input")
    WebElement searchInput;

    @FindBy(css = "body > main > div > div._37icv01 > div:nth-child(3) > a")
    WebElement exploreRhapsodyLink;

    //  Main method (SAME as your TestMain call)
    public void searchRhapsody(String ship) {

        System.out.println("=> Entering Search Query");

        wait.until(ExpectedConditions.visibilityOf(searchInput));

        searchInput.clear();
        searchInput.sendKeys(ship);

        System.out.println(" Query Entered: " + ship);

        //  Trigger search
        searchInput.sendKeys(Keys.ENTER);
        System.out.println("Search triggered");

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("=> Waiting for Explore Rhapsody");

        wait.until(ExpectedConditions.visibilityOf(exploreRhapsodyLink));

        // Scroll
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", exploreRhapsodyLink);

        //  Click safely
        try {
            wait.until(ExpectedConditions.elementToBeClickable(exploreRhapsodyLink));
            exploreRhapsodyLink.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", exploreRhapsodyLink);
        }

        System.out.println("Clicked Explore Rhapsody");
    }
}
