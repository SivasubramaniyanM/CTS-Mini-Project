
package com.selenium.objectRepositories;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class FilterPage {

    WebDriver driver;
    WebDriverWait wait;

    public FilterPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(8));
    }

    public void applyCruiseDates() {

        System.out.println("=> Applying Cruise Dates / Month Selection");

        // CHECK IF NEW UI MONTH PANEL IS ALREADY VISIBLE
        if (driver.findElements(By.cssSelector("div[data-testid='search-field-departure-date']")).size() > 0
                || driver.findElements(By.cssSelector("button[data-testid*='month-button']")).size() > 0) {

            System.out.println("--NEW UI detected → selecting months directly");

            // DIRECTLY SELECT MONTHS (NO CLICK)
            selectMonth("Jun", 6);
            selectMonth("Jul", 7);
            selectMonth("Aug", 8);
            selectMonth("Sep", 9);

            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                e.printStackTrace();
            }

            System.out.println("--Months selected (NEW UI)");
        }
        else {

            System.out.println("OLD UI detected → using filter button");

            By filterDate = By.cssSelector("button[data-testid='date-filter-button']");
            By searchDate = By.cssSelector("div[data-testid='search-field-departure-date-button']");

            WebElement cruiseDates;

            try {
                cruiseDates = wait.until(ExpectedConditions.elementToBeClickable(filterDate));
            } catch (Exception e) {
                cruiseDates = wait.until(ExpectedConditions.elementToBeClickable(searchDate));
            }

            cruiseDates.click();

            // Select months
            selectMonth("Jun", 6);
            selectMonth("Jul", 7);
            selectMonth("Aug", 8);
            selectMonth("Sep", 9);

            try {
                WebElement applyBtn = wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.cssSelector("button[data-testid='search-all-selected-filters-button']")
                        )
                );

                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyBtn);

            } catch (Exception e) {
                driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
            }



            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//h1[contains(text(),'Cruise Search Results')]")
            ));

            System.out.println("Months selected (OLD UI)");
        }
    }

    public void selectMonth(String monthName, int monthIndex) {

        try {
            // OLD STRUCTURE
            WebElement month = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button//span[text()='" + monthName + "']")
                    )
            );

            System.out.println("Using span locator for " + monthName);

            // KEEP YOUR SLEEP
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                e.printStackTrace();
            }

            month.click();

        } catch (Exception e) {

            // NEW STRUCTURE
            WebElement month = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button[data-testid='month-button-2026-" + monthIndex + "']")
                    )
            );

            System.out.println("Using button locator for " + monthName);

            month.click();
        }
    }



    public void applyDeparturePort() {
        System.out.println("=> Applying Departure Port filter");
        By filterPort = By.cssSelector("button[data-testid='departure-port-filter-button']");
        By searchPort = By.cssSelector("div[data-testid='search-field-departure-port-button']");

        WebElement departure;

        // SAME LOGIC: try filter, else search bar
        try {
            departure = wait.until(
                    ExpectedConditions.elementToBeClickable(filterPort)
            );
            System.out.println("Using filter page departure");

        } catch (Exception e) {

            departure = wait.until(
                    ExpectedConditions.elementToBeClickable(searchPort)
            );
            System.out.println("Using search bar departure");
        }

        departure.click();

        // Select port (same for both UI)
        WebElement port = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[text()='San Juan, Puerto Rico']")
                )
        );

        port.click();

        // ONLY APPLY FOR OLD UI
        try {
            WebElement applyBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button[data-testid='search-all-selected-filters-button']")
                    )
            );
            try{
                Thread.sleep(1000);
            }
            catch (Exception e){
                e.printStackTrace();
            }

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyBtn);

            System.out.println("Applied using Apply button (OLD UI)");

        } catch (Exception e) {
            // NEW UI → NO apply button → DO NOTHING
            System.out.println("NEW UI detected → Skip Apply");
        }

        System.out.println("Departure Port Selected");
    }

    public void applyDestination() {

        System.out.println("=> Applying Destination filter");

        By filterDestination = By.cssSelector("button[data-testid='destination-filter-button']");
        By searchDestination = By.cssSelector("div[data-testid='search-field-destination-button']");

        WebElement destination;

        // SAME LOGIC
        try {
            destination = wait.until(
                    ExpectedConditions.elementToBeClickable(filterDestination)
            );
            System.out.println("Using filter page destination");

        } catch (Exception e) {

            destination = wait.until(
                    ExpectedConditions.elementToBeClickable(searchDestination)
            );
            System.out.println("Using search bar destination");
        }

        destination.click();

        WebElement dest;

        try {
            // OLD UI (span)
            dest = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[text()='Caribbean']")
                    )
            );

            dest.click();
            System.out.println("Selected Caribbean using span");

        } catch (Exception e) {

            // NEW UI (CORRECT FROM YOUR IMAGE )
            dest = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button[data-testid='featured-destination-item-CAR']")
                    )
            );

            dest.click();
            System.out.println("Selected Caribbean using button");
        }

        // APPLY ONLY FOR OLD UI
        try {
            WebElement applyBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button[data-testid='search-all-selected-filters-button']")
                    )
            );

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyBtn);

            System.out.println("Applied using Apply button (OLD UI)");

        } catch (Exception e) {
            //  NEW UI → DO NOTHING
            System.out.println("NEW UI → Skip Apply");
        }

        System.out.println("Destination Selected");
    }

public void applyNights() {

    System.out.println("=> Applying Nights filter");

    try {
        // OLD UI (popup filter)
        wait.until(ExpectedConditions.urlContains("/cruises"));

        WebElement nights = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[data-testid='number-of-nights-filter-button']")
                )
        );

        nights.click();

        // KEEP YOUR SLEEP
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'6 - 8')]")
        )).click();

        WebElement applyBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[data-testid='search-all-selected-filters-button']")
                )
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyBtn);

        wait.until(ExpectedConditions.urlContains("/cruises"));

        System.out.println("OLD UI Nights Applied");

    } catch (Exception e) {

        //  NEW UI (direct buttons - from your screenshot)
        System.out.println("NEW UI Nights filter");

        try {
            WebElement nightsBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button[data-testid='nights-button-6-8']")
                    )
            );

            nightsBtn.click();

            // KEEP YOUR SLEEP
            try {
                Thread.sleep(1000);
            } catch (Exception ex) {
                ex.printStackTrace();
            }

        } catch (Exception ex) {

            //  fallback using text (very safe)
            WebElement nightsText = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[contains(text(),'6 - 8 nights')]")
                    )
            );

            nightsText.click();
        }

        // wait for update
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1[contains(text(),'Cruise Search Results')]")
        ));

        System.out.println("✅ NEW UI Nights Applied");
    }
}

    public void sortByLowestPrice() {

        System.out.println("=> Sorting by Price Low to High");

        try {
            // OLD UI (dropdown type)
            WebElement sortDropdown = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//p[text()='Recommended']")
                    )
            );

            sortDropdown.click();

            try {
                Thread.sleep(1000); // keep your sleep
            } catch (Exception e) {
                e.printStackTrace();
            }

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//p[contains(text(),'Price lowest to highest')]")
            )).click();

            System.out.println("OLD UI sorting used");

        } catch (Exception e) {

            System.out.println(" NEW UI sorting used");

            try {
                // NEW UI → radio button
                WebElement option = wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.cssSelector("input[data-testid='sort-option-PRICE_LOW_TO_HIGH']")
                        )
                );

                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);

                try {
                    Thread.sleep(1000); // keep your sleep
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

            } catch (Exception ex) {

                WebElement optionText = wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.xpath("//span[contains(text(),'Price low to high')]")
                        )
                );

                optionText.click();
            }
        }

        //  IMPORTANT FIX
        // Wait for page refresh using result count change OR loading stability

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1[contains(text(),'Cruise Search Results')]")
        ));

        // NEW WAIT (THIS FIXES YOUR ISSUE)
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("div[aria-busy='true']")
        ));

        System.out.println("Sorted Lowest to Highest");
    }
    public void clickSearchCruises() {

        System.out.println("=> Clicking Search Cruises");

        try {
            WebElement searchBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button[data-testid='search-button']")
                    )
            );

            searchBtn.click();
            // Wait for result page
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//h1[contains(text(),'Cruise Search Results')]")
            ));

            //  Wait for loading to finish (VERY IMPORTANT)
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.cssSelector("div[aria-busy='true']")
            ));

            System.out.println("Search executed");

        } catch (Exception e) {
            // OLD UI
            System.out.println(" OLD UI → Search not required");
        }
    }

public void printResultCount() {

    By resultLocator = By.xpath(
            "//h1[contains(text(),'Cruise Search Results')]//span | " +
                    "//h1[contains(text(),'Cruise Search Results')]/following-sibling::span"
    );

    String count = "";

    for (int i = 0; i < 3; i++) {
        try {

            WebElement result = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(resultLocator)
            );

            count = result.getText();
            break;

        } catch (StaleElementReferenceException e) {
            System.out.println("Retrying to get result count...");
        }
    }

    System.out.println("Cruise Search Results Count: " + count);
}

}