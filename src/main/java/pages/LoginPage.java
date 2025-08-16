package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    By usernameFieldLocator = By.cssSelector("#user-name");
    By passwordFieldLocator = By.cssSelector("#password");
    By loginButtonLocator = By.cssSelector("[name='login-button']");

    public LoginPage enterUsername(String username){
        driver.findElement(usernameFieldLocator).sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password){
        driver.findElement(passwordFieldLocator).sendKeys(password);
        return this;
    }

    public HomePage clickLoginButton(){
        driver.findElement(loginButtonLocator).click();
        return new HomePage(driver);
    }
}
