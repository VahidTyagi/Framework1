package base;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import factory.DriverFactory;
import utils.configReader;

public class baseclass {
	
	// ------------ Added for Extent Reports ------------
    public static WebDriver driver;

    public static WebDriver getDriver() {
        return driver;
    }
    // ---------------------------------------------------

    public String baseUrl;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        // 1. Read config
        configReader config = new configReader();
        baseUrl = config.getProperty("baseUrl");
        String browser = config.getProperty("browser");

        // 2. Initialize WebDriver
        driver = DriverFactory.createDriver(browser);

        // 3. Browser setup
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));

        // 4. Go to base URL
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ------------ Added for Extent Reports Screenshot ------------
    public static String takeScreenshot(String testName) {

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String path = System.getProperty("user.dir") + "/reports/screenshots/" + testName + ".png";

            FileUtils.copyFile(src, new File(path));
            return path;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    // --------------------------------------------------------------

}
