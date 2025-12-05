package miniproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeFish {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	    
		String fishlinklocator="img[src='../images/fish_icon.gif']";
		WebElement fishlink=driver.findElement(By.cssSelector(fishlinklocator));
	    fishlink.click();
	    
	    String productpage="categoryId=FISH";
	    String productxpath="//a[text()='FI-SW-01']";
	    if(driver.getCurrentUrl().contains(productpage)) {
	    	driver.findElement(By.xpath(productxpath)).click();
	    	System.out.println("product clicked");
	    }
	
	    String addtocart="FI-SW-01";
	
	    
	    if(driver.getCurrentUrl().contains(addtocart)) {
	    	driver.findElement(By.xpath("(//a[contains(text(),'Add')])[1]")).click();
	    	System.out.println("product added to cart ");
	    }
	
	    String checkout="workingItemId=EST-1";
		
	    
	    if(driver.getCurrentUrl().contains(checkout)) {
	    	driver.findElement(By.xpath("//a[contains(text(),'Pr')]")).click();
	    	System.out.println("product ready to checkout ");
	    }
	
	}

}
