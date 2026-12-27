package com.portfolio.qa.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WikiArticlePage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By closeGamesPopup = AppiumBy.id("org.wikipedia:id/closeButton");
    private final By articleTitle = AppiumBy.xpath("//android.webkit.WebView//android.widget.TextView[1]");

    public WikiArticlePage(AndroidDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public void dismissPopupIfPresent() {
        List<WebElement> popups = driver.findElements(closeGamesPopup);
        if (!popups.isEmpty()) {
            popups.get(0).click();
        }
    }

    public String getArticleTitle() {
        dismissPopupIfPresent();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(articleTitle)).getText().trim();
    }

    public boolean scrollToTextAndVerify(String text) {
        dismissPopupIfPresent();
        WebElement element = driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().textContains(\"" + text + "\"))"
        ));
        return element.isDisplayed();
    }
}
