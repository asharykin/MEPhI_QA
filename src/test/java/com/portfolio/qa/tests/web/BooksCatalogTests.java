package com.portfolio.qa.tests.web;

import com.portfolio.qa.pages.web.BookDetailsPage;
import com.portfolio.qa.pages.web.CatalogPage;
import com.portfolio.qa.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class BooksCatalogTests extends BaseWebTest {

    @Test(description = "Проверка отображения главной страницы каталога и количества книг")
    public void testMainCatalogPageLoadsCorrectly() {
        CatalogPage catalogPage = new CatalogPage(driver, ConfigReader.getInt("web.timeout"));

        Assert.assertEquals(catalogPage.getHeaderText(), "All products", "Неверный заголовок главной страницы");
        Assert.assertEquals(catalogPage.getBooksCountOnPage(), 20, "На главной странице должно отображаться 20 книг");
    }

    @DataProvider(name = "categoriesData")
    public Object[][] categoriesData() {
        return new Object[][]{
                {"Travel"},
                {"Mystery"},
                {"Science Fiction"}
        };
    }

    @Test(dataProvider = "categoriesData", description = "Проверка навигации по категориям меню")
    public void testCategoryNavigation(String categoryName) {
        CatalogPage catalogPage = new CatalogPage(driver, ConfigReader.getInt("web.timeout"));
        catalogPage.selectCategory(categoryName);

        Assert.assertEquals(catalogPage.getHeaderText(), categoryName, "Заголовок не соответствует выбранной категории");
        Assert.assertTrue(catalogPage.getBooksCountOnPage() > 0, "В категории должны отображаться книги");
    }

    @Test(description = "Проверка перехода на страницу детальной информации о книге")
    public void testOpenBookDetails() {
        CatalogPage catalogPage = new CatalogPage(driver, ConfigReader.getInt("web.timeout"));
        BookDetailsPage detailsPage = catalogPage.openFirstBook();

        Assert.assertFalse(detailsPage.getBookTitle().isEmpty(), "Название книги не должно быть пустым");
        Assert.assertTrue(detailsPage.getBookPrice().startsWith("£"), "Цена должна отображаться в фунтах стерлингов");
        Assert.assertTrue(detailsPage.isInStock(), "Книга должна быть в наличии");
        Assert.assertTrue(detailsPage.isDescriptionDisplayed(), "Описание книги должно отображаться");
    }

    @Test(description = "Проверка работы пагинации в каталоге")
    public void testCatalogPagination() {
        CatalogPage catalogPage = new CatalogPage(driver, ConfigReader.getInt("web.timeout"));
        Assert.assertTrue(catalogPage.getPagerText().contains("Page 1 of"), "Изначально должна быть открыта 1-я страница");

        catalogPage.clickNextPage();
        Assert.assertTrue(catalogPage.getPagerText().contains("Page 2 of"), "После клика Next должна открыться 2-я страница");
    }
}
