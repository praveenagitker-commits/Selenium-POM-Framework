package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UserPage {

    WebDriver driver;

    public UserPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By successMessage =
            By.xpath("//strong[contains(text(),'Congratulations')]");

    By logoutButton =
            By.linkText("Log out");

    // Actions

    public boolean isSuccessMessageDisplayed() {
        return driver.findElement(successMessage).isDisplayed();
    }

    public String getSuccessMessageText() {
        return driver.findElement(successMessage).getText();
    }

    public boolean isLogoutButtonDisplayed() {
        return driver.findElement(logoutButton).isDisplayed();
    }

    public void clickLogout() {
        driver.findElement(logoutButton).click();
    }

    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }
}