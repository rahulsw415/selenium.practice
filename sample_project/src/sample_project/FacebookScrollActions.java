package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FacebookScrollActions {
    public static void main(String[] args) throws InterruptedException {

        // Setup ChromeDriver
    	System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open Facebook
        driver.get("https://www.facebook.com/");

        // Create Actions instance
        Actions actions = new Actions(driver);

        // 1️⃣ Scroll down using PAGE_DOWN
        actions.sendKeys(Keys.PAGE_DOWN).perform();
        Thread.sleep(2000);

        // 2️⃣ Scroll up using PAGE_UP
        actions.sendKeys(Keys.PAGE_UP).perform();
        Thread.sleep(2000);

        // 3️⃣ Scroll down a little using ARROW_DOWN
        actions.sendKeys(Keys.ARROW_DOWN).perform();
        Thread.sleep(2000);

        // 4️⃣ Scroll up a little using ARROW_UP
        actions.sendKeys(Keys.ARROW_UP).perform();
        Thread.sleep(2000);

        // 5️⃣ Scroll until a specific element (Example: "Create new account" button)
        WebElement createAccountBtn = driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']"));
        actions.moveToElement(createAccountBtn).perform(); // moves + scrolls into view
        Thread.sleep(2000);

        // Close
        driver.quit();
    }
}
