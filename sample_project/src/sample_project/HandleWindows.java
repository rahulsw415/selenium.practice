package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class HandleWindows {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://letcode.in/window");

            // 1️⃣ Store Parent Window ID
            String parentWindow = driver.getWindowHandle();
            System.out.println("Parent Window ID: " + parentWindow);

            // 2️⃣ Open Home Page (New Tab)
            driver.findElement(By.id("home")).click();
            Set<String> allWindows = driver.getWindowHandles();
            for (String win : allWindows) {
                if (!win.equals(parentWindow)) {
                    driver.switchTo().window(win);
                    System.out.println("Switched to new tab, Title: " + driver.getTitle());
                    driver.close(); // close the new tab
                }
            }
            driver.switchTo().window(parentWindow);

            // 3️⃣ Open Multiple Windows
            driver.findElement(By.xpath("//button[text()='Muiltiple windows']")).click();
            allWindows = driver.getWindowHandles();
            System.out.println("Number of windows after click: " + allWindows.size());

            for (String win : allWindows) {
                driver.switchTo().window(win);
                System.out.println("Window Title: " + driver.getTitle());
            }

            // Close all except parent
            for (String win : allWindows) {
                if (!win.equals(parentWindow)) {
                    driver.switchTo().window(win);
                    driver.close();
                }
            }
            driver.switchTo().window(parentWindow);

            // 4️⃣ Open Separate Window (Pop-up type)
            driver.findElement(By.id("multi")).click();
            allWindows = driver.getWindowHandles();
            System.out.println("After Separate Window, total windows: " + allWindows.size());

            for (String win : allWindows) {
                if (!win.equals(parentWindow)) {
                    driver.switchTo().window(win);
                    System.out.println("Pop-up Title: " + driver.getTitle());
                    driver.close();
                }
            }
            driver.switchTo().window(parentWindow);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
