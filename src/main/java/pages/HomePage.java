package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;

public class HomePage {
	private WebDriver driver;

    private By productSortDropdown = By.className("product_sort_container");
    private By addToCartBtn = By.id("add-to-cart-sauce-labs-backpack");
    private By addToCartBtn2 = By.id("add-to-cart-sauce-labs-fleece-jacket");
    private By cartIcon = By.className("shopping_cart_link");
    private By toggleMenuIcon = By.id("react-burger-menu-btn");
    private By logoutMenuButton = By.id("logout_sidebar_link");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Select sort option: {option}")
    public void selectDropdown(String value) {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.visibilityOfElementLocated(productSortDropdown));
        Select dropdown = new Select(driver.findElement(productSortDropdown));
        dropdown.selectByVisibleText(value); 

    }

    @Step("Add first product to cart")    
    public void addProductToCart() {
        driver.findElement(addToCartBtn).click();
    }
    
    @Step("Add Second product to cart")    
    public void addSecondProductToCart() {
        driver.findElement(addToCartBtn2).click();
    }
    
    @Step("Go to cart page")
    public void goToCart() {
        driver.findElement(cartIcon).click();
    }
    
    @Step("Click Toggle Menu Icon")
    public void clickToggleMenuIcon() {
    driver.findElement(toggleMenuIcon).click();
    }
    
    @Step("Click side menu Login")
    public void clickLogOutMenuButton() {
    driver.findElement(logoutMenuButton).click();
    }
    
}



