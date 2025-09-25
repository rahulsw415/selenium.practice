package sample_project;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class PopUpTabWindowHandling {
    public static void main(String[] args) throws InterruptedException {
        // Setup WebDriver
    	System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Navigate to practice site
        driver.get("https://testautomationpractice.blogspot.com/");

        // ********** 1. Handle JavaScript Alert Pop Up **********
        driver.findElement(By.id("alertBtn")).click();  // Click on alert button
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        alert.accept();  // Click OK on alert

        // ********** 2. Handle New Tab **********
        String parentWindow = driver.getWindowHandle();
        driver.findElement(By.xpath("//button[text()='New Tab']")).click(); // Opens new tab
       
        // Handle New Window Message
        driver.findElement(By.xpath("//button[text()='New Window Message']")).click();

        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                System.out.println("New Tab Title: " + driver.getTitle());
                driver.close(); // Close new tab
            }
        }
        driver.switchTo().window(parentWindow); // Back to parent

        // ********** 3. Handle New Window **********
        driver.findElement(By.xpath("//button[text()='New Window']")).click(); // Opens new window

        allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                System.out.println("New Window Title: " + driver.getTitle());
                driver.close(); // Close new window
            }
        }
        driver.switchTo().window(parentWindow);

        // Quit browser
        driver.quit();
    }
}
