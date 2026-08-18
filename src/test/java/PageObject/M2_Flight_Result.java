package PageObject;

import static org.testng.Assert.assertEquals;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.util.Assert;

public class M2_Flight_Result  extends TestbaseClass  {

	
	public M2_Flight_Result(WebDriver driver)
	{
		
		super(driver);  
		
	}
	
	
	
	 @FindBy(xpath = "//*[text()='Book']")
	    List<WebElement> countflight;
	 
	 	 
	 	 
	 public void countflight() {
	    	
		System.out.println(countflight.size());
			 
		
		 
	    }

}
