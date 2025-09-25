package sample_project;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableToExcel {
    public static void main(String[] args) throws Exception {
        
        // 1. Setup Selenium
    	System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe"); 

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/tables");
        
        // 2. Create new Excel workbook
        Workbook workbook = new XSSFWorkbook();
        
        // ================== Example 1 ==================
        Sheet sheet1 = workbook.createSheet("Example1");
        WebElement table1 = driver.findElement(By.id("table1"));
        
        // Get all rows (including header)
        List<WebElement> rows1 = table1.findElements(By.tagName("tr"));
        
        for (int i = 0; i < rows1.size(); i++) {
            Row excelRow = sheet1.createRow(i);
            List<WebElement> cols = rows1.get(i).findElements(By.tagName("th"));
            if (cols.isEmpty()) { // if not header row, fetch td
                cols = rows1.get(i).findElements(By.tagName("td"));
            }
            
            for (int j = 0; j < cols.size(); j++) {
                excelRow.createCell(j).setCellValue(cols.get(j).getText());
            }
        }
        
        // ================== Example 2 ==================
        Sheet sheet2 = workbook.createSheet("Example2");
        WebElement table2 = driver.findElement(By.id("table2"));
        
        List<WebElement> rows2 = table2.findElements(By.tagName("tr"));
        
        for (int i = 0; i < rows2.size(); i++) {
            Row excelRow = sheet2.createRow(i);
            List<WebElement> cols = rows2.get(i).findElements(By.tagName("th"));
            if (cols.isEmpty()) {
                cols = rows2.get(i).findElements(By.tagName("td"));
            }
            
            for (int j = 0; j < cols.size(); j++) {
                excelRow.createCell(j).setCellValue(cols.get(j).getText());
            }
        }
        
        // 3. Save Excel file
        File file = new File("WebTableData.xlsx");
        FileOutputStream fos = new FileOutputStream(file);
        workbook.write(fos);
        fos.close();
        workbook.close();
        
        System.out.println("Data written to Excel: " + file.getAbsolutePath());
        
        // 4. Quit browser
        driver.quit();
    }
}
