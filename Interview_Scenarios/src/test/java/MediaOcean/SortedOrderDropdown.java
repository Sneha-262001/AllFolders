package MediaOcean;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SortedOrderDropdown {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://practicetestautomation.com/practice-test-table/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
WebElement dd = driver.findElement(By.xpath("//select[@id='sortBy']"));
Select s=new Select(dd);
s.selectByVisibleText("Course Name");

List<WebElement> courses = driver.findElements(By.xpath("//table/tbody/tr/td[@headers='col_course']"));
boolean isSorted=true;
for(int i=0;i<courses.size()-1;i++) {
	String first = courses.get(i).getText().trim();
	String next = courses.get(i+1).getText().trim();
	if(first.compareToIgnoreCase(next)>0) {
		isSorted=false;
		break;
	}
}
	if(isSorted) {
		System.out.println("Sorted");
	}
	else {
		System.out.println("not sorted");
	}
	


}
}
