package com.portfolio.qa.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CatalogPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageHeader = By.cssSelector(".page-header h1");
    private final By bookCards = By.cssSelector("article.product_pod");
    private final By nextButton = By.cssSelector("li.next a");
    private final By pagerInfo = By.cssSelector("li.current");

    public CatalogPage(WebDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public String getHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader)).getText().trim();
    }

    public int getBooksCountOnPage() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(bookCards));
        return driver.findElements(bookCards).size();
    }

    public void selectCategory(String categoryName) {
        By categoryLocator = By.xpath("//div[@class='side_categories']//a[normalize-space()='" + categoryName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(categoryLocator)).click();
    }

    public BookDetailsPage openFirstBook() {
        List<WebElement> books = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(bookCards));
        books.get(0).findElement(By.cssSelector("h3 a")).click();
        return new BookDetailsPage(driver, 10);
    }

    public void clickNextPage() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }

    public String getPagerText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pagerInfo)).getText().trim();
    }
}
