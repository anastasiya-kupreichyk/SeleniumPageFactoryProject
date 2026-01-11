package com.factorypages;


import com.factorypages.BaseTest;
import com.factorypages.HomePage;
import com.factorypages.WordPressHostingPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class SmokeTests extends BaseTest {

    @Test
    @DisplayName("Smoke Test 3: Verify pricing cards are displayed on WordPress page")
    public void testPricingCardsDisplayed() {
        // Arrange
        HomePage homePage = new HomePage(driver);

        // Act
        WordPressHostingPage wordPressPage = homePage.clickWordPressHosting();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        int pricingCardsCount = wordPressPage.getPricingCardsCount();
        boolean isPricingButtonDisplayed = wordPressPage.isPricingButtonDisplayed();

        // Assert
        assertTrue(pricingCardsCount > 0,
                "At least one pricing card should be displayed");
        assertTrue(isPricingButtonDisplayed,
                "Pricing button should be visible");

        System.out.println("✓ Test 3 Passed: Pricing cards are displayed");
        System.out.println("  Number of pricing cards: " + pricingCardsCount);
    }

    @Test
    @DisplayName("Smoke Test 4: Verify page elements integrity")
    public void testPageElementsIntegrity() {
        // Arrange
        HomePage homePage = new HomePage(driver);

        // Act & Assert - проверяем несколько ключевых элементов
        assertTrue(homePage.isLogoDisplayed(),
                "Logo should be displayed");

        String pageTitle = homePage.getPageTitle();
        assertFalse(pageTitle.isEmpty(),
                "Page title should not be empty");

        String currentUrl = homePage.getCurrentUrl();
        assertTrue(currentUrl.startsWith("https://"),
                "Site should use HTTPS protocol");

        System.out.println("✓ Test 4 Passed: All page elements are intact");
        System.out.println("  Page Title: " + pageTitle);
        System.out.println("  URL: " + currentUrl);
    }
}