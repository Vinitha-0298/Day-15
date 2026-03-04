package demo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DragndDrop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		driver.manage().window().maximize();
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.className("demo-frame")));
		List<WebElement> photoManager = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@id='gallery']/li")));
	    WebElement trash = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("trash")));
	    Actions mouseAction=new Actions(driver);
	    for(WebElement photo:photoManager) {
	    	mouseAction.dragAndDrop(photo,trash).perform();
          }     
	     if(driver.findElements(By.id("trash")).size()>0);{
	    	 System.out.println("images moved to trash ");
	     }
	      driver.quit();
	}

}
