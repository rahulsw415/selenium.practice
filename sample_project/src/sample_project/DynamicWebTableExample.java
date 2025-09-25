package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class DynamicWebTableExample {
    public static void main(String[] args) {
        // Set ChromeDriver path
    	System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe"); 

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/tables");

        // Open the URL
        driver.get("https://the-internet.herokuapp.com/tables");

        // Locate table by ID
        WebElement table = driver.findElement(By.id("table1"));

        // Get all rows (excluding header)
        List<WebElement> rows = table.findElements(By.xpath(".//tbody/tr"));
        System.out.println("Total rows: " + rows.size());

        // Get all columns of first row (to know column count)
        List<WebElement> columns = rows.get(0).findElements(By.tagName("td"));
        System.out.println("Total columns: " + columns.size());

        // Loop through rows and columns
        for (int i = 0; i < rows.size(); i++) {
            List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
            for (int j = 0; j < cells.size(); j++) {
                System.out.print(cells.get(j).getText() + " | ");
            }
            System.out.println();
        }

        // Example: Find a row with Last Name "Smith" and click the Edit button
        for (WebElement row : rows) {
            String lastName = row.findElement(By.xpath("./td[1]")).getText(); // 1st column is Last Name
            if (lastName.equals("Smith")) {
                row.findElement(By.xpath(".//a[text()='edit']")).click();
                break;
            }
        }

        // Close the browser
        driver.quit();
    }
}
