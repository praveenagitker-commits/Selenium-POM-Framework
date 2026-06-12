package pageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    //locator
    By textUsername = By.name("username");
    By textPassword = By.name("password");
    By submitButton = By.xpath("//button[@id='submit']");

    //Actions
    public void enterUsername(String uname) {
        driver.findElement(textUsername).sendKeys(uname);

    }

    public void enterPassword(String pwd) {
        driver.findElement(textPassword).sendKeys(pwd);
    }
    public void clickLogin() {
        driver.findElement(submitButton).click();
    }
}