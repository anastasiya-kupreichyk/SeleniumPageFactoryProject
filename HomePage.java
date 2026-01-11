package com.factorypages;

import com.factorypages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    // Элементы страницы с использованием @FindBy
    @FindBy(css = "a.site-logo")
    private WebElement logo;

    @FindBy(xpath = "//a[contains(text(), 'WordPress Hosting')]")
    private WebElement wordpressHostingLink;

    @FindBy(css = "button.nav-toggle")
    private WebElement mobileMenuButton;

    @FindBy(xpath = "//a[contains(@href, '/contact')]")
    private WebElement contactLink;

    @FindBy(css = "input[type='search']")
    private WebElement searchInput;

    // Конструктор
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Публичные методы - сервисы страницы

    public boolean isLogoDisplayed() {
        return isElementDisplayed(logo);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public WordPressHostingPage clickWordPressHosting() {
        clickElement(wordpressHostingLink);
        return new WordPressHostingPage(driver);
    }

    public ContactPage clickContactLink() {
        clickElement(contactLink);
        return new ContactPage(driver);
    }

    public HomePage openMobileMenu() {
        if (mobileMenuButton.isDisplayed()) {
            clickElement(mobileMenuButton);
        }
        return this;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}