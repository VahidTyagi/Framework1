package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage {
	
	public WebDriver driver;

    // Constructor
    public Homepage(WebDriver driver) {
        this.driver = driver;
    }
    
    // ============================================================
    // 1️⃣ GET PAGE TITLE
    // ============================================================
    public String getHomePageTitle() {
        return driver.getTitle();
    }
    
    // 2 click on Gmail button 
    public void clickGmailButton() {
    	driver.findElement(By.xpath("//a[contains(text(),'Gmail')]")).click();
    }


}
