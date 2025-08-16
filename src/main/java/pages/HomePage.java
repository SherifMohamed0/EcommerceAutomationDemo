package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    By cartLocator = By.cssSelector(".shopping_cart_link");
    By menuLocator = By.id("react-burger-menu-btn");
    By logoutButtonLocator = By.id("logout_sidebar_link");
    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }


    public HomePage addProductToCart(String productName){
        String addButtonLocator = "add-to-cart-" + productName.toLowerCase().replace(" " , "-");
        System.out.println(addButtonLocator);
        driver.findElement(By.id(addButtonLocator)).click();
        return this;
    }

    public HomePage removeProductFromCart(String productName){
        String removeButtonLocator = "remove-" + productName.toLowerCase().replace(" " , "-");
        System.out.println(removeButtonLocator);
        driver.findElement(By.id(removeButtonLocator)).click();
        return this;
    }

    public CartPage goToCartPage(){
        driver.findElement(cartLocator).click();
        return new CartPage(driver);
    }

    public LoginPage clickLogout(){
        driver.findElement(menuLocator).click();
        System.out.println("Menu Clicked");
        wait.until(ExpectedConditions.elementToBeClickable(logoutButtonLocator));
        driver.findElement(logoutButtonLocator).click();
        System.out.println("Clicking logout button");
        return new LoginPage(driver);
    }

}
