package PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class M1_SearchFlightObject extends TestbaseClass  {

	
	public M1_SearchFlightObject(WebDriver driver)
	{
		
		super(driver);  
		
	}
	
	 
	 
	 @FindBy(xpath = "//*[text()='Round Trip']")
	    WebElement RoundTrip;

		
	 

	    @FindBy(xpath = "(//*[text()='From'])[1]")
	    WebElement fromCity;

	    @FindBy(xpath = "(//div[@class='flex flex-grow items-center']//input)[1]")
	    WebElement fromInput;
	    
	    @FindBy(xpath = "/html/body/main/div[2]/div[1]/div[3]/div[2]/div[1]/div[1]/div[3]/div[1]/div[1]/div[2]/p[1]/span[1]")
	    WebElement selctoption;
	    
	    
	

	    

	    @FindBy(xpath = "/html/body/main/div[2]/div[1]/div[3]/div[2]/div[1]/div[2]/div[2]/div/div/div[2]/input")
	    WebElement toInputCITY;
	    
	    @FindBy(xpath = "/html/body/main/div[2]/div[1]/div[3]/div[2]/div[1]/div[2]/div[3]/div[1]/div[1]/div[2]/p[1]/span[1]")
	    WebElement SelecttoInputCITY;
	    
	   
	 
	    
	    
	    @FindBy(xpath = "(//*[text()='23'])[1]")
	    WebElement DeparturedateClick;
	    
	    @FindBy(xpath = "(//*[text()='1'])[3]")
	    WebElement ReturndateClick;
   
	  
	    
	    
	    @FindBy(xpath = "(//div//button[@data-testid='2'])[1]")
	    WebElement passangerqauntity;
	    
	    @FindBy(xpath = " //button[text()='Done']")
	    WebElement passangerDone;
	 

	    @FindBy(xpath = "//button[text()='Search']")
	    WebElement searchButton;

	 
	    
	    public void verifyRoundTrip() {
	    	RoundTrip.click();
	        
	    }
	    
	    public void enterOrigin(String city) {
	        fromCity.click();
	        fromInput.sendKeys(city);
	       selctoption.click();
	    }
	    
	    public void enterDestination(String city2) {
	    	toInputCITY.sendKeys(city2);
	    	SelecttoInputCITY.click();
	    }

	   
	    public void Departuretextbox() {
	    	
	    	DeparturedateClick.click();
	    }
	    public void returndate() {
	    	ReturndateClick.click();
	   	
	    }
	    public void passangerbox1() {
	    	
	    	passangerqauntity.click();
	    	passangerDone.click();
	    	
	    }
	    public void searchButton1() {
	    	searchButton.click();
	    	
	    		      
	    }
	    
	    
	    
}
	  
	