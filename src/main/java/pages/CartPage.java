package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.qameta.allure.Step;


public class CartPage {

	private WebDriver driver;

    private By checkoutButton = By.id("checkout");
    private By continueShopping = By.cssSelector("button[data-test='continue-shopping']");
    private By cartBadge = By.className("shopping_cart_badge");
    private By firstProductName = By.id("item_4_title_link");
    private By firstProductPrice = By.cssSelector("[data-test='inventory-item-price']");
    private By secondProductName = By.id("item_5_title_link");
    private By secondProductPrice = By.xpath("(//div[@data-test='inventory-item-price'])[2]");
    

    public CartPage(WebDriver driver) {
        this.driver = driver;                                        
    }
    
    @Step("Click ContinueShopping")
    public void clickContinueShopping() {
    driver.findElement(continueShopping).click();
    }
    
    
    public String getCartBadgeNumber() {
        try {
        	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
            return badge.getText();
        } catch (Exception e) {
            return "0"; 
        }
    }


    @Step("Click CheckOut button")
    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
    
    @Step("Get First Product Name")
    public String getFirstProductName() {
    return driver.findElement(firstProductName).getText();
    }
    
    @Step("Get Second Product Name")
    public String getSecondProductName() {
    return driver.findElement(secondProductName).getText();
    }
    
    @Step("Get First Product Price")
    public String getFirstProductPrice() {
    return driver.findElement(firstProductPrice).getText();
    }
    
    @Step("Get Second Product Price")
    public String getSecondProductPrice() {
    return driver.findElement(secondProductPrice).getText();
    }
}
