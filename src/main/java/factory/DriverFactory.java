package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
	
	public static WebDriver createDriver(String browser) {
        WebDriver driver;
       

        if (browser == null) {
            browser = "chrome";
        }

        switch(browser.toLowerCase()) {
            case "chrome":
                // If using WebDriverManager (recommended), you can setup driver automatically.
                // Example: WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                // e.g. options.addArguments("--headless");
                driver = new ChromeDriver(options);
                break;
            /*
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            */
            default:
                throw new IllegalArgumentException("Browser \"" + browser + "\" not supported.");
        }

        return driver;
    }

}
