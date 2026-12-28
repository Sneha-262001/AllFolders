package scenariosMock;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Spotify {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://open.spotify.com/");
        driver.findElement(By.xpath("//span[text()='Log in']")).click();
        driver.findElement(By.xpath("//input[@autocomplete='username']")).sendKeys("amith.ej05@gmail.com");
        driver.findElement(By.xpath("//span[text()='Continue']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@aria-owns='search-dropdown']")));

        FileInputStream fis = new FileInputStream("./src/test/resources/TestData2.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

        Sheet namesSheet = wb.getSheet("Names");
        Row row = namesSheet.getRow(0);
        String searchValue = row.getCell(0).toString();
        driver.findElement(By.xpath("//input[@aria-owns='search-dropdown']")).sendKeys(searchValue);
        driver.findElement(By.xpath("//div[contains(@class,'encore-text-title-medium')]")).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,300)");
        List<WebElement> artistNames =driver.findElements(By.xpath("//div[@class='J_3tQnLWkbEcYffbaUL4']"));
        Sheet outputSheet = wb.getSheet("Sachin");
        for (int i = 0; i < artistNames.size(); i++) {
            outputSheet.createRow(i).createCell(0).setCellValue(artistNames.get(i).getText());
        }

        FileOutputStream fos = new FileOutputStream("./src/test/resources/TestData2.xlsx");
        wb.write(fos);
        wb.close();

        driver.quit();
    }
}
