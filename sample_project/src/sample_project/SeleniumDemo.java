package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class SeleniumDemo {
    public static void main(String[] args) {
        // Set path to chromedriver
    	System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe"); 

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();

        try {
            // Navigate to demo site
            driver.get("https://the-internet.herokuapp.com/");

            // -------------------
            // 1. Handle Alerts
            // -------------------
            driver.findElement(By.linkText("JavaScript Alerts")).click();

            // JS Alert
            driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
            Alert alert = driver.switchTo().alert();
            System.out.println("Alert text: " + alert.getText());
            alert.accept(); // click OK

            // JS Confirm
            driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
            Alert confirm = driver.switchTo().alert();
            System.out.println("Confirm text: " + confirm.getText());
            confirm.dismiss(); // click Cancel

            // JS Prompt
            driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
            Alert prompt = driver.switchTo().alert();
            System.out.println("Prompt text: " + prompt.getText());
            prompt.sendKeys("Hello Selenium");
            prompt.accept();

            // -------------------
            // 2. Handle Multiple Windows
            // -------------------
            driver.navigate().to("https://the-internet.herokuapp.com/windows");
            String originalWindow = driver.getWindowHandle();

            driver.findElement(By.linkText("Click Here")).click();

            Set<String> allWindows = driver.getWindowHandles();
            for (String window : allWindows) {
                if (!window.equals(originalWindow)) {
                    driver.switchTo().window(window);
                    System.out.println("New window title: " + driver.getTitle());
                    driver.close(); // close new window
                }
            }

            driver.switchTo().window(originalWindow);
            System.out.println("Back to original window: " + driver.getTitle());

            // -------------------
            // 3. Navigation
            // -------------------
            driver.navigate().to("https://the-internet.herokuapp.com/dropdown");
            WebElement dropdown = driver.findElement(By.id("dropdown"));
            dropdown.click();
            dropdown.findElement(By.xpath("//option[text()='Option 2']")).click();
            System.out.println("Selected dropdown option: " + dropdown.findElement(By.xpath("//option[@selected='selected']")).getText());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
