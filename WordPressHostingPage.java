package com.factorypages;


import com.factorypages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import java.util.List;

public class WordPressHostingPage extends BasePage {

    // Использование @FindBy
    @FindBy(xpath = "//h1[contains(text(), 'WordPress')]")
    private WebElement pageHeader;

    @FindBy(css = "button.btn-primary")
    private WebElement getPricingButton;

    // Использование @FindBys для списка элементов
    @FindBys({
            @FindBy(css = ".pricing-card")
    })
    private List<WebElement> pricingCards;

    @FindBy(xpath = "//a[contains(text(), 'Features')]")
    private WebElement featuresTab;

    @FindBy(css = ".testimonial-section")
    private WebElement testimonialSection;

    public WordPressHostingPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageHeaderDisplayed() {
        return isElementDisplayed(pageHeader);
    }

    public String getPageHeaderText() {
        return getElementText(pageHeader);
    }

    public int getPricingCardsCount() {
        waitForElementVisible(pricingCards.get(0));
        return pricingCards.size();
    }

    public boolean isPricingButtonDisplayed() {
        return isElementDisplayed(getPricingButton);
    }

    public WordPressHostingPage clickFeaturesTab() {
        clickElement(featuresTab);
        return this;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isTestimonialSectionDisplayed() {
        return isElementDisplayed(testimonialSection);
    }
}