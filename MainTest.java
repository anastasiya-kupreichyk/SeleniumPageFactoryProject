package com.factorypages;


import com.factorypages.BaseTest;
import com.factorypages.HomePage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest extends BaseTest {

    @Test
    @DisplayName("Smoke Test 1: Verify Home Page loads successfully")
    public void testHomePageLoadsSuccessfully() {
        // Arrange - создаем объект страницы
        HomePage homePage = new HomePage(driver);

        // Act - выполняем действия
        String pageTitle = homePage.getPageTitle();
        boolean isLogoDisplayed = homePage.isLogoDisplayed();
        String currentUrl = homePage.getCurrentUrl();

        // Assert - проверяем результаты (ВНЕ класса страницы!)
        assertNotNull(pageTitle, "Page title should not be null");
        assertTrue(pageTitle.contains("InMotion") || pageTitle.contains("Hosting"),
                "Page title should contain 'InMotion' or 'Hosting'");
        assertTrue(isLogoDisplayed, "Logo should be displayed on the home page");
        assertTrue(currentUrl.contains("inmotionhosting.com"),
                "URL should contain 'inmotionhosting.com'");

        System.out.println("✓ Test 1 Passed: Home Page loaded successfully");
        System.out.println("  Page Title: " + pageTitle);
        System.out.println("  Current URL: " + currentUrl);
    }

    @Test
    @DisplayName("Smoke Test 2: Verify navigation to WordPress Hosting page")
    public void testNavigationToWordPressHosting() {
        // Arrange
        HomePage homePage = new HomePage(driver);

        // Act - переход на страницу WordPress Hosting
        var wordPressPage = homePage.clickWordPressHosting();

        // Даем странице время загрузиться
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверяем элементы на новой странице
        boolean isHeaderDisplayed = wordPressPage.isPageHeaderDisplayed();
        String headerText = wordPressPage.getPageHeaderText();
        String currentUrl = wordPressPage.getCurrentUrl();

        // Assert - все проверки ВНЕ класса страницы
        assertTrue(isHeaderDisplayed, "WordPress Hosting page header should be displayed");
        assertTrue(headerText.toLowerCase().contains("wordpress"),
                "Page header should contain 'WordPress'");
        assertTrue(currentUrl.contains("wordpress"),
                "URL should contain 'wordpress'");

        System.out.println("✓ Test 2 Passed: Successfully navigated to WordPress Hosting page");
        System.out.println("  Header Text: " + headerText);
        System.out.println("  Current URL: " + currentUrl);
    }
}