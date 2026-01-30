package tests;

import base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.HomePage;
import pages.CartPage;
import pages.CheckoutPage;
import utils.ExcelUtils;
import listeners.ExtentTestListener;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.io.IOException;

public class LoginTest extends BaseTest {

	@DataProvider(name = "loginData")
	public Object[][] loginDataProvider() throws IOException {
	    ExcelUtils excel = new ExcelUtils("src/test/resources/testdata.xlsx", "Sheet1");
	    Object[][] rawData = excel.getData();  // <-- rawData declared here
	    excel.close();

	    // List to hold valid rows
	    List<Object[]> validDataList = new ArrayList<>();

	    for (Object[] row : rawData) {
	        if (row == null) {
	            continue;
	        }

	        String username = row.length > 0 && row[0] != null ? row[0].toString().trim() : "";
	        String password = row.length > 1 && row[1] != null ? row[1].toString().trim() : "";

	        if (!username.isEmpty() && !password.isEmpty()) {
	            validDataList.add(row);
	        } else {
	            System.out.println("Skipping invalid data row: " + Arrays.toString(row));
	        }
	    }

	    System.out.println("Valid rows count for DataProvider: " + validDataList.size());

	    Object[][] validData = new Object[validDataList.size()][];

	    for (int i = 0; i < validDataList.size(); i++) {
	        validData[i] = validDataList.get(i);
	    }

	    return validData;
	}
    @Test(dataProvider = "loginData")
    public void sauceDemoEndToEndTest(String username, String password, String expectedError) throws InterruptedException, IOException {

        LoginPage loginPage = new LoginPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        if (username == null || password == null) {
            throw new org.testng.SkipException("Skipping null test data");
        }


        // Enter credentials
        loginPage.enterUsername(username);
        ExtentTestListener.logStep("Enter username:");
        loginPage.enterPassword(password);
        ExtentTestListener.logStep("Enter password");
        loginPage.clickLogin();
        ExtentTestListener.logStep("Click Login button");

        // INVALID LOGIN FLOW
        if (!expectedError.isEmpty()) {
            try {
                Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                System.out.println("Alert text: " + alert.getText());
                alert.accept();
            } catch (Exception ignored) {}

            // Assert error displayed
            Assert.assertTrue(loginPage.isErrorDisplayed(), "Expected error message not displayed");
            System.out.println("Invalid login handled: " + loginPage.getErrorMessage());

            // Log step in Extent
            ExtentTestListener.logStep("Invalid login for user: " + username + " handled successfully");

            // Skip remaining steps for this invalid login row
            throw new org.testng.SkipException("Skipping end-to-end steps for invalid login row: " + username);
        }
        // Handle alert if present
        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert text: " + alert.getText());
            alert.accept();
        } catch (Exception ignored) {}

        // Home page
        HomePage homePage = new HomePage(driver);
        homePage.selectDropdown("Price (low to high)");
        ExtentTestListener.logStep("Select sort option");
        homePage.addProductToCart();
        ExtentTestListener.logStep("Add first product to cart");
        homePage.goToCart();
        ExtentTestListener.logStep("Go to cart page");
        // Cart
        CartPage cartPage = new CartPage(driver);
        
        String firstProductName = cartPage.getFirstProductName();
        ExtentTestListener.logStep("Get First Product Name");
        String firstProductPrice = cartPage.getFirstProductPrice();
        ExtentTestListener.logStep("Get First Product Price");
        ExcelUtils cartProductsExcel =
                new ExcelUtils("src/test/resources/testdata.xlsx", "Sheet2");
        int row = 1;
        
        cartProductsExcel.writeCellData(row, 1, firstProductName);
        cartProductsExcel.writeCellData(row, 2, firstProductPrice);
        cartProductsExcel.writeCellData(row, 3, "Data 1");

        homePage.clickToggleMenuIcon();
        ExtentTestListener.logStep("Click Toggle Menu Icon");
        homePage.clickLogOutMenuButton();
        ExtentTestListener.logStep("Click LogOut Menu Button");
        
        LoginPage loginPageAfterLogout = new LoginPage(driver);

        loginPageAfterLogout.enterUsername(username);
        ExtentTestListener.logStep("Enter username");
        loginPageAfterLogout.enterPassword(password);
        ExtentTestListener.logStep("Enter password");
        loginPageAfterLogout.clickLogin();
        ExtentTestListener.logStep("Click Login");
        homePage.addSecondProductToCart();
        ExtentTestListener.logStep("Add second product to cart");
        homePage.goToCart();
        ExtentTestListener.logStep("Go to cart page");
        
        String secondProductName = cartPage.getSecondProductName();
        ExtentTestListener.logStep("Get Second Product Name");
        String secondProductPrice = cartPage.getSecondProductPrice();
        ExtentTestListener.logStep("Get Second Product Price");
        int row22 = 2;
        cartProductsExcel.writeCellData(row22, 1, secondProductName);
        cartProductsExcel.writeCellData(row22, 2, secondProductPrice);
        cartProductsExcel.writeCellData(row22, 3, "Data 2");
        
        cartProductsExcel.close();
        
        cartPage.clickCheckout();
        ExtentTestListener.logStep("Click Checkout button");

        // Checkout
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.enterDetails("Pavan", "G", "535558");
        
        String enteredFirstName  = checkout.getFirstName();
        String enteredLastName   = checkout.getLastName();
        String enteredPostalCode = checkout.getPostalCode();

        // Print to console
        System.out.println("Entered Checkout Data:");
        System.out.println("First Name: " + enteredFirstName);
        System.out.println("Last Name: " + enteredLastName);
        System.out.println("Postal Code: " + enteredPostalCode);
        ExcelUtils checkoutExcel =
                new ExcelUtils("src/test/resources/testdata.xlsx", "Sheet3");
        int row1 = 1;

        // Row 1 = first data row (after header)
        String firstName  = checkoutExcel.getCellData(1, 1);
        String lastName   = checkoutExcel.getCellData(1, 2);
        String postalCode = checkoutExcel.getCellData(1, 3);

        checkoutExcel.writeCellData(row1, 1, enteredFirstName);    
        checkoutExcel.writeCellData(row1, 2, enteredLastName);    
        checkoutExcel.writeCellData(row1, 3, enteredPostalCode);   
        checkoutExcel.writeCellData(row1, 4, "PASS"); 
       
        checkout.clickContinue();
        ExtentTestListener.logStep("Click Continue button");
        checkout.clickFinish();
        ExtentTestListener.logStep("Click Finish button");
        checkout.clickBackHome();
        ExtentTestListener.logStep("Click BackHome button");
        homePage.selectDropdown("Name (Z to A)");
        ExtentTestListener.logStep("Select sort option");
        homePage.addSecondProductToCart();   
        ExtentTestListener.logStep("Add second product to cart");
        homePage.goToCart();
        ExtentTestListener.logStep("Go to cart Page");
        String cartNumber = cartPage.getCartBadgeNumber();
        System.out.println("Cart badge shows: " + cartNumber);
        
        ExtentTestListener.logStep("Validate badge number");
        // Assert cart number is 1
        Assert.assertEquals(cartNumber, "1", "Cart count mismatch after adding products");
        cartPage.clickCheckout();
        ExtentTestListener.logStep("Click Checkout button");
        checkout.enterDetails("Virat", "Kohli", "580383");
        String firstName2  = checkout.getFirstName();
        String lastName2   = checkout.getLastName();
        String postalCode2 = checkout.getPostalCode();

        // Write 2nd row in Excel
        int row2 = 2; // second data row
        checkoutExcel.writeCellData(row2, 1, firstName2);
        checkoutExcel.writeCellData(row2, 2, lastName2);
        checkoutExcel.writeCellData(row2, 3, postalCode2);
        checkoutExcel.writeCellData(row2, 4, "PASS");
        
        System.out.println("Both 1st and 2nd row data written to Excel successfully.");
        checkoutExcel.close();
        
        checkout.clickContinue();
        ExtentTestListener.logStep("Click Continue button");
        checkout.clickFinish();
        ExtentTestListener.logStep("Click Finish button");
        
        Assert.assertEquals(
                checkout.getSuccessMessage(),
                "Thank you for your order!",
                "Order success message mismatch"
        );

        Assert.assertTrue(checkout.isOrderComplete(),
                "Order was not completed successfully");

        System.out.println("End-to-end flow completed successfully.");
    }
}
