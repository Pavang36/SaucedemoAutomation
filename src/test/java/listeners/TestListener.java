package listeners;

import base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            if(BaseTest.driver != null) {
                File src = ((TakesScreenshot) BaseTest.driver)
                        .getScreenshotAs(OutputType.FILE);
                File dest = new File("screenshots/" + result.getName() + ".png");
                FileUtils.copyFile(src, dest);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
