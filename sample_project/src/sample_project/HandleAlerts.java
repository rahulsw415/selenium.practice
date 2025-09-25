package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandleAlerts {
    public static void main(String[] args) {
        // Set chromedriver path
        System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, 10);

        try {
            driver.get("https://letcode.in/alert");

            // 1️⃣ Simple Alert
            driver.findElement(By.id("accept")).click();
            Alert simpleAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Simple Alert text: " + simpleAlert.getText());
            simpleAlert.accept();

            // 2️⃣ Confirm Alert
            driver.findElement(By.id("confirm")).click();
            Alert confirmAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Confirm Alert text: " + confirmAlert.getText());
            confirmAlert.dismiss(); // cancel

            // 3️⃣ Prompt Alert
            driver.findElement(By.id("prompt")).click();
            Alert promptAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Prompt Alert text: " + promptAlert.getText());
            promptAlert.sendKeys("Rahul");   // enter text
            promptAlert.accept();

            // 4️⃣ Modern (Sweet) Alert
            driver.findElement(By.id("modern")).click();

            // Wait for Sweet Alert OK button
            WebElement okBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//button[@class='swal-button swal-button--confirm']")
                    )
            );
            System.out.println("Modern Alert appeared");
            okBtn.click();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
