package com.factorypages;


import com.factorypages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContactPage extends BasePage {

    @FindBy(xpath = "//h1[contains(text(), 'Contact')]")
    private WebElement contactHeader;

    @FindBy(id = "name")
    private WebElement nameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "message")
    private WebElement messageTextArea;

    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    public boolean isContactHeaderDisplayed() {
        return isElementDisplayed(contactHeader);
    }

    public ContactPage enterName(String name) {
        typeText(nameInput, name);
        return this;
    }

    public ContactPage enterEmail(String email) {
        typeText(emailInput, email);
        return this;
    }

    public ContactPage enterMessage(String message) {
        typeText(messageTextArea, message);
        return this;
    }

    public ContactPage clickSubmit() {
        clickElement(submitButton);
        return this;
    }
}