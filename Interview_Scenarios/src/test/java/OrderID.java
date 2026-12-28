import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrderID {
	public static void main(String[] args) throws SQLException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//navigate to url
		driver.get("URL");
		//find search bar
		driver.findElement(By.id("id")).sendKeys("mobiles");
		//add product to cart
		driver.findElement(By.xpath("xpath")).click();
		String parent = driver.getWindowHandle();
		//open cart page
		driver.findElement(By.name("name")).click();
		//switch control to that page

		Set<String> allwin = driver.getWindowHandles();
		for(String win:allwin) {
			driver.switchTo().window(win);
			if(driver.getTitle().equalsIgnoreCase("Amazon")) {
				break; y
			}

		}
		//add details 
		driver.findElement(By.xpath("")).sendKeys("address");

		//place order by clicking buy 
		//do payment 

		//connect with database
		Connection con = DriverManager.getConnection(
				"url", "un", "pwd");

		String query = "SELECT OrderID FROM product ORDER BY OrderID DESC LIMIT 1";

		ResultSet result = con.createStatement().executeQuery(query);

		if (result.next()) {
			String latestOrderId = result.getString("OrderID");

			System.out.println("Latest Order ID: " + latestOrderId);
		}

		con.close();
	}
}
