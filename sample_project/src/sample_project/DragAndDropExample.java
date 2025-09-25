package sample_project;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropExample {
    public static void main(String[] args) throws InterruptedException {
        // Set path of chromedriver (adjust as per your system)
        System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open the page
        driver.get("https://letcode.in/droppable");

        // Locate draggable and droppable elements
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));

        // Perform drag and drop
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).build().perform();
        
        /**actions.clickAndHold(source)
        .moveToElement(target)
        .release()
        .build()
        .perform();
        **/

        // Wait to see the result
        Thread.sleep(3000);

        // Verify drop text
        String droppedText = target.getText();
        System.out.println("Drop area text: " + droppedText);

        driver.quit();
    }
}
