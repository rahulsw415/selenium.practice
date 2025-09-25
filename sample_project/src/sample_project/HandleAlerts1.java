package sample_project;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAlerts1 {
    public static void main(String[] args) throws InterruptedException {
        // Set ChromeDriver path (adjust path as per your system)
        System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open the page
        driver.get("https://letcode.in/alert");

        // Create WebDriverWait
        WebDriverWait wait = new WebDriverWait(driver, 10);

        // 1. Simple Alert
        driver.findElement(By.id("accept")).click();
        wait.until(ExpectedConditions.alertIsPresent());   // wait for alert
        Alert simpleAlert = driver.switchTo().alert();
        System.out.println("Simple Alert Text: " + simpleAlert.getText());
        simpleAlert.accept();   // click OK

        // 2. Confirm Alert
        driver.findElement(By.id("confirm")).click();
        wait.until(ExpectedConditions.alertIsPresent());
        Alert confirmAlert = driver.switchTo().alert();
        System.out.println("Confirm Alert Text: " + confirmAlert.getText());
        confirmAlert.dismiss();   // click Cancel

        // 3. Prompt Alert
        driver.findElement(By.id("prompt")).click();
        wait.until(ExpectedConditions.alertIsPresent());
        Alert promptAlert = driver.switchTo().alert();
        System.out.println("Prompt Alert Text: " + promptAlert.getText());
        promptAlert.sendKeys("Selenium User");   // enter text
        promptAlert.accept();   // click OK

        // 4. Modern Alert (Sweet Alert → not real browser alert)
     //   driver.findElement(By.id("modern")).click();
     //   wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'OK')]"))).click();

        Thread.sleep(2000);
        driver.quit();
    }
}
