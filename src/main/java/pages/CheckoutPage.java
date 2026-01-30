package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;  

public class CheckoutPage {

	private WebDriver driver;

    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By successMessage = By.cssSelector("h2.complete-header");
    private By backHomeButton = By.id("back-to-products");


    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Enter checkout details: {fname} {lname}, {zip}")
    public void enterDetails(String fname, String lname, String zip) {
        driver.findElement(firstName).sendKeys(fname);
        driver.findElement(lastName).sendKeys(lname);
        driver.findElement(postalCode).sendKeys(zip);
    }
    
    public String getFirstName() {
        return driver.findElement(firstName).getAttribute("value");
    }

    public String getLastName() {
        return driver.findElement(lastName).getAttribute("value");
    }

    public String getPostalCode() {
        return driver.findElement(postalCode).getAttribute("value");
    }
    
    @Step("Click Continue")
    public void clickContinue() {
        driver.findElement(continueButton).click();
    }
    
    @Step("Click Finish")
    public void clickFinish() {
    	  driver.findElement(finishButton).click();
    }
    
    @Step("Get success message")
    public String getSuccessMessage() {                             
        return driver.findElement(successMessage).getText();
    }
    
    @Step("Check if order is complete")
    public boolean isOrderComplete() {
        return getSuccessMessage().equals("Thank you for your order!");
    }

    @Step("Click BackHome button")
    public void clickBackHome() {
    driver.findElement(backHomeButton).click();
    }
}
