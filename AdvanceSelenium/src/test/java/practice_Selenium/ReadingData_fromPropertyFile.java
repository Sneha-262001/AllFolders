package practice_Selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ReadingData_fromPropertyFile {

	public static void main(String[] args) throws Exception {
		
			//create the object representation of file
			FileInputStream fis = new FileInputStream("./src/test/resources/CommonData.property");
			
			//object for property files
			Properties p= new Properties();
			
			//load all the keys
			p.load(fis);
			
			//fetching the values using getProperty
			String browser = p.getProperty("browser");
			String url = p.getProperty("url");
			String un = p.getProperty("username");
			String pwd = p.getProperty("password");
			System.out.println(browser);
			System.out.println(url);
			System.out.println(un);
			System.out.println(pwd);
			
			//launch the browser
			WebDriver driver=null;
		
			if(browser.equalsIgnoreCase("chrome")) {
				driver=new ChromeDriver();
				
			}
			else if(browser.equalsIgnoreCase("firefox")) {
				driver=new FirefoxDriver();
			}
			else if(browser.equalsIgnoreCase("edge")) {
				driver=new EdgeDriver();
			}
			driver.manage().window().maximize();
		
			//enter the url
			driver.get(url);
			
			//entering the username and password and clicking theloginbutton
			driver.findElement(By.name("user_name")).sendKeys(un);
			driver.findElement(By.name("user_password")).sendKeys(pwd);
			driver.findElement(By.id("submitButton")).click();
	}

}
