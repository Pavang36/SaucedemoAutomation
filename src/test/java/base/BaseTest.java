package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


import io.github.bonigarcia.wdm.WebDriverManager;  

public class BaseTest {

    public static WebDriver driver;

    @BeforeClass 
    public void setUp() {

        WebDriverManager.chromedriver().setup();

        //Chrome options to disable password breach popup
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-features=PasswordLeakDetection");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            try {
                // Accept any alerts before quitting
                driver.switchTo().alert().accept();
            } catch (Exception ignored) {
                // No alert present, safe to ignore
            }
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Error quitting browser: " + e.getMessage());
            }
            driver = null;
        }
    }

}
