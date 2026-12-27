package com.portfolio.qa.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BookDetailsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By bookTitle = By.cssSelector(".product_main h1");
    private final By bookPrice = By.cssSelector(".product_main .price_color");
    private final By stockAvailability = By.cssSelector(".product_main .instock");
    private final By productDescription = By.cssSelector("#product_description + p");

    public BookDetailsPage(WebDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public String getBookTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bookTitle)).getText().trim();
    }

    public String getBookPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bookPrice)).getText().trim();
    }

    public boolean isInStock() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(stockAvailability)).getText();
        return text.contains("In stock");
    }

    public boolean isDescriptionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productDescription)).isDisplayed();
    }
}
