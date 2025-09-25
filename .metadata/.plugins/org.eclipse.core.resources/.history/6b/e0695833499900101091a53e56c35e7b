package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;

public class KeyboardSimulation {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com/");
        driver.manage().window().maximize();

        WebElement searchBox = driver.findElement(By.name("q"));
        
        Actions actions = new Actions(driver);

        // Type "Selenium WebDriver" in CAPS using SHIFT key
        actions.keyDown(Keys.SHIFT)
               .sendKeys(searchBox, "selenium webdriver")
               .keyUp(Keys.SHIFT)
               .perform();

        Thread.sleep(2000);

        // Press ENTER to search
        actions.sendKeys(Keys.ENTER).perform();

        Thread.sleep(3000);
        driver.quit();
    }
}
