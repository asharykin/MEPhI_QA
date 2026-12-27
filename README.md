# UI & Mobile Test Automation Project (Selenium + Appium + TestNG)

Учебный проект по автоматизации тестирования веб-приложения и Android-приложения на стеке **Java 17**, **Selenium WebDriver**, **Appium** и **TestNG** с использованием паттерна **Page Object Model (POM)**.

## Стек технологий
* **Язык:** Java 17
* **Сборщик:** Maven
* **Тестовый фреймворк:** TestNG 7.10.2
* **Веб-автоматизация:** Selenium WebDriver 4.27.0 + WebDriverManager 5.9.2
* **Мобильная автоматизация:** Appium Java Client 9.3.0 (UiAutomator2)

---

## Покрытые тестовые сценарии

### 1. Веб-тесты (`https://books.toscrape.com/`)
* `testMainCatalogPageLoadsCorrectly` — проверка загрузки главной страницы каталога и отображения 20 карточек товаров.
* `testCategoryNavigation` — параметризованный тест (`@DataProvider`) перехода по разделам меню (*Travel*, *Mystery*, *Science Fiction*).
* `testOpenBookDetails` — переход в карточку книги и проверка заголовка, цены, наличия на складе и описания.
* `testCatalogPagination` — проверка переключения страниц каталога по кнопке *Next*.

### 2. Мобильные тесты (Android-приложение Wikipedia)
* `testMainScreenDisplayed` — пропуск стартового онбординга и проверка отображения строки поиска на главном экране.
* `testSearchAndOpenArticle` — поиск статьи по ключевому слову (`Appium`), открытие первой статьи и сверка заголовка.
* `testScrollArticleToSection` — прокрутка статьи (`Selenium (software)`) с помощью `UiScrollable` до раздела `References`.
* `testChangeLanguageAndSearch` — переключение языка поиска на русский (`RU`) и выполнение поиска на русском языке.

---

## Требования к окружению
1. **JDK 17** или выше (установлена переменная `JAVA_HOME`).
2. **Apache Maven 3.8+**.
3. **Google Chrome** актуальной версии (драйвер скачивается автоматически через `WebDriverManager`).
4. **Node.js & Appium Server 2.x**:
   ```bash
   npm install -g appium
   appium driver install uiautomator2
   ```
5. **Android Studio / Android SDK** (установлена переменная `ANDROID_HOME`) и запущенный Android-эмулятор (например, `Pixel_6_API_33`) с установленным приложением **Wikipedia** (`org.wikipedia`).

---

## Инструкция по запуску

### 1. Конфигурация
При необходимости отредактируйте параметры в файле `src/test/resources/config.properties` (имя эмулятора `android.device.name`, адрес сервера Appium или таймауты).

### 2. Запуск только веб-тестов
Запуск веб-тестов не требует запущенного Appium-сервера:
```bash
mvn test -Dtest=BooksCatalogTests
```

### 3. Запуск мобильных тестов
1. Запустите Android-эмулятор и убедитесь, что он виден в системе:
   ```bash
   adb devices
   ```
2. В отдельном терминале запустите Appium Server:
   ```bash
   appium
   ```
3. Запустите мобильные тесты:
   ```bash
   mvn test -Dtest=WikipediaTests
   ```

### 4. Запуск всего набора тестов (через `testng.xml`)
При запущенном эмуляторе и сервере Appium выполните:
```bash
mvn clean test
```

## Отчеты о тестировании
После завершения прогона стандартные HTML-отчеты TestNG формируются автоматически в директории:
`target/surefire-reports/index.html`
