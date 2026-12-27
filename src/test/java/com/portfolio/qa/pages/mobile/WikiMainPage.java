package com.portfolio.qa.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WikiMainPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By skipOnboardingButton = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private final By searchContainer = AppiumBy.id("org.wikipedia:id/search_container");
    private final By searchInputField = AppiumBy.id("org.wikipedia:id/search_src_text");
    private final By searchResultTitles = AppiumBy.id("org.wikipedia:id/page_list_item_title");
    private final By searchLangButton = AppiumBy.id("org.wikipedia:id/search_lang_button");

    public WikiMainPage(AndroidDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public void skipOnboardingIfPresent() {
        List<WebElement> skipBtns = driver.findElements(skipOnboardingButton);
        if (!skipBtns.isEmpty()) {
            skipBtns.get(0).click();
        }
    }

    public boolean isSearchContainerDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchContainer)).isDisplayed();
    }

    public void searchArticle(String query) {
        wait.until(ExpectedConditions.elementToBeClickable(searchContainer)).click();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInputField));
        input.sendKeys(query);
    }

    public WikiArticlePage openFirstSearchResult() {
        List<WebElement> results = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchResultTitles));
        results.get(0).click();
        return new WikiArticlePage(driver, 15);
    }

    public int getSearchResultsCount() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchResultTitles)).size();
    }

    public void switchSearchLanguageToRussian() {
        wait.until(ExpectedConditions.elementToBeClickable(searchContainer)).click();
        wait.until(ExpectedConditions.elementToBeClickable(searchLangButton)).click();
        By russianLangOption = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Русский\")");
        wait.until(ExpectedConditions.elementToBeClickable(russianLangOption)).click();
    }

    public String getCurrentSearchLanguageCode() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchLangButton)).getText();
    }
}
