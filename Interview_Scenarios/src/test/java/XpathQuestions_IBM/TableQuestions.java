package XpathQuestions_IBM;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TableQuestions {
	WebDriver driver=new ChromeDriver();
	
@Test
public void  remove_duplicates() {
	driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	List<WebElement> ages = driver.findElements(By.xpath("//table/tbody/tr/td[3]"));
	Set s=new HashSet<>();
	for(WebElement age:ages) {
		s.add(age.getText());
	}
	System.out.println(s);
}

@Test
public void check_duplicates() {
	driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	List<WebElement> ages = driver.findElements(By.xpath("//table/tbody/tr/td[3]"));

	String target = "39";
	int count = 0;

	for (WebElement age : ages) {

	    if (age.getText().equals(target)) {
	        count++;
	    }
	}

	if (count == 1) {
	    System.out.println(target + " is Unique");
	} else if (count > 1) {
	    System.out.println(target + " has Duplicates");
	} 
	}

@Test
public void squareRoot() {
	driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	String targetAge = driver.findElement(By.xpath("//table/tbody/tr[1]/td[3]")).getText();
	double age = Double.parseDouble(targetAge);
	double squareRoot = Math.sqrt(age);
	System.out.println(squareRoot);
	int a=(int)squareRoot;
	System.out.println(a);
}

@Test
public void firstAndSecondRowData() {
	driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	List<WebElement> firstSecond = driver.findElements(By.xpath("//table/tbody/tr[position()=1]/td[position()<=2]"));
for(WebElement fs:firstSecond) {
	System.out.println(fs.getText());
}
}

@Test
public void uniqueWithoutCollection() {
	driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	List<WebElement> ages = driver.findElements(By.xpath("//table/tbody/tr/td[3]"));

	for (int i = 0; i < ages.size(); i++) {

	    String current = ages.get(i).getText();
	    int count = 0;

	    for (int j = 0; j < ages.size(); j++) {

	        if (current.equals(ages.get(j).getText())) {
	            count++;
	        }
	    }

	    if (count == 1) {
	        System.out.println(current + " is Unique");
	    }
	}
}


@Test
public void taregtElementUnique() {
	driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	List<WebElement> ages = driver.findElements(By.xpath("//table/tbody/tr/td[3]"));
	String target = "39";
	int count = 0;

	for (WebElement age : ages) {

	    if (age.getText().equals(target)) {
	        count++;
	    }
	}

	if (count > 1) {
	    System.out.println(target + " is Duplicate");
	} else if (count == 1) {
	    System.out.println(target + " is Unique");
	} 
}


@Test
public void removeDuplicates() {
	//navigate to application
	driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	
	//find the elements in 3rd column
	List<WebElement> ages = driver.findElements(By.xpath("//table/tbody/tr/td[3]"));
	//iterate
	for (int i = 0; i < ages.size(); i++) {
//gettext
	    String current = ages.get(i).getText();
	//check whether it is present
	   boolean alreadyPresent=false;
//check next element is same or what 
	    for (int j =i+1; j <ages.size(); j++) {

	        if (current.equals(ages.get(j).getText())) {
	        	alreadyPresent=true;
	        	break;
	        }
	    }
	         if(!alreadyPresent) {
	        	System.out.println(current);
	        }
	        
	        
	        }
	        }
@Test
public void square() {
	driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
	WebElement age = driver.findElement(By.xpath("//table/tbody/tr[1]/td[3]"));
	String num = age.getText();
	int a=Integer.parseInt(num);
	double square = Math.pow(a, 2);
	System.out.println(square);
	int b=(int)square;
	System.out.println(b);

}
	 

}



