package com.portfolio.qa.tests.mobile;

import com.portfolio.qa.pages.mobile.WikiArticlePage;
import com.portfolio.qa.pages.mobile.WikiMainPage;
import com.portfolio.qa.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaTests extends BaseMobileTest {

    @Test(description = "Проверка отображения главного экрана Wikipedia после пропуска онбординга")
    public void testMainScreenDisplayed() {
        WikiMainPage mainPage = new WikiMainPage(driver, ConfigReader.getInt("mobile.timeout"));
        mainPage.skipOnboardingIfPresent();

        Assert.assertTrue(mainPage.isSearchContainerDisplayed(), "Строка поиска должна отображаться на главном экране");
    }

    @Test(description = "Поиск статьи по ключевому слову и проверка заголовка открытой статьи")
    public void testSearchAndOpenArticle() {
        WikiMainPage mainPage = new WikiMainPage(driver, ConfigReader.getInt("mobile.timeout"));
        mainPage.skipOnboardingIfPresent();
        mainPage.searchArticle("Appium");

        Assert.assertTrue(mainPage.getSearchResultsCount() > 0, "Список результатов поиска не должен быть пустым");

        WikiArticlePage articlePage = mainPage.openFirstSearchResult();
        Assert.assertEquals(articlePage.getArticleTitle(), "Appium", "Заголовок открытой статьи должен совпадать с запросом");
    }

    @Test(description = "Прокрутка статьи до секции References и проверка её наличия")
    public void testScrollArticleToSection() {
        WikiMainPage mainPage = new WikiMainPage(driver, ConfigReader.getInt("mobile.timeout"));
        mainPage.skipOnboardingIfPresent();
        mainPage.searchArticle("Selenium (software)");

        WikiArticlePage articlePage = mainPage.openFirstSearchResult();
        boolean isSectionVisible = articlePage.scrollToTextAndVerify("References");

        Assert.assertTrue(isSectionVisible, "Секция 'References' должна быть найдена после прокрутки статьи");
    }

    @Test(description = "Смена языка поиска на русский и проверка поиска на русском языке")
    public void testChangeLanguageAndSearch() {
        WikiMainPage mainPage = new WikiMainPage(driver, ConfigReader.getInt("mobile.timeout"));
        mainPage.skipOnboardingIfPresent();
        mainPage.switchSearchLanguageToRussian();

        Assert.assertEquals(mainPage.getCurrentSearchLanguageCode().toUpperCase(), "RU", "Код языка поиска должен измениться на RU");

        mainPage.searchArticle("Автоматизация тестирования");
        Assert.assertTrue(mainPage.getSearchResultsCount() > 0, "Должны отобразиться результаты поиска на русском языке");
    }
}
