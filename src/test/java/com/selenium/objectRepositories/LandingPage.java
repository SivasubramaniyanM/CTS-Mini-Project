
package com.selenium.objectRepositories;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

public class LandingPage {

    WebDriver driver;
    WebDriverWait wait;

    public LandingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(xpath = "//div[@class='notification-banner__section-close']")
    WebElement closePopupBtn;

    @FindBy(css = "#global-nav-search-button search-bar-container div button")
    WebElement searchIcon;

    @FindBy(id = "search-bar-input")
    WebElement searchInput;

    public void closePopup() {
        wait.until(ExpectedConditions.visibilityOf(closePopupBtn));
        closePopupBtn.click();
        System.out.println("Popup Is Closed");
    }

    public void clickSearchIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(searchIcon));
        searchIcon.click();
        System.out.println("Search Button Is Clicked");
    }

    public void openSearchPage() {
        closePopup();
        clickSearchIcon();
    }
}