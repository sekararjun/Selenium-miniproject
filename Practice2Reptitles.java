package miniproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice2Reptitles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	    
		String reptitlelinklocator="img[src=\"../images/reptiles_icon.gif\"]";
		WebElement reptitleslink=driver.findElement(By.cssSelector(reptitlelinklocator));
		reptitleslink.click();
	    
	    String productpage="categoryId=REPTILES";
	    String productxpath="//a[text()='RP-SN-01']";
	    if(driver.getCurrentUrl().contains(productpage)) {
	    	driver.findElement(By.xpath(productxpath)).click();
	    	System.out.println("product clicked");
	    }
	
	    String addtocart="RP-SN-01";
	
	    
	    if(driver.getCurrentUrl().contains(addtocart)) {
	    	driver.findElement(By.xpath("(//a[contains(text(),'Add')])[1]")).click();
	    	System.out.println("product added to cart ");
	    }
	
	    String checkout="workingItemId=EST-11";
		
	    
	    if(driver.getCurrentUrl().contains(checkout)) {
	    	driver.findElement(By.xpath("//a[contains(text(),'Pr')]")).click();
	    	System.out.println("product ready to checkout ");
	    }
	
	}

}
