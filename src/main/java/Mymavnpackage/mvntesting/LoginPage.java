package Mymavnpackage.mvntesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage 
{
	  WebDriver driver;
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	  
		@FindBy(xpath="//input[@id='ap_email_login']")
		WebElement phoneno;
		
				
		//@FindBy(xpath="//span[@class='nav-action-inner']")
		//@FindBy(xpath="//input[@id='ap_email_login']")		
		//WebElement codedropdown;
		
		@FindBy(xpath="//span[@class='a-dropdown-container']/descendant::span[contains(@id,'dropdown')]")
		WebElement countrycodedropdown;
		
		@FindBy(xpath="//a[contains(text(),'India ')]")
		WebElement countrycode;
		
		//@FindBy(xpath="//input[@type='submit']")
		//WebElement continuebutton;
		
		
		@FindBy(xpath="//input[@type='submit']")
		WebElement submit;
		
		
		@FindBy(xpath="//div/label[contains(text(),'Password')]")
		WebElement passwordDisplay;
		
		@FindBy(xpath="//input[@type='password']")		
		WebElement password;
		
		@FindBy(xpath="//input[@id='signInSubmit']")
		WebElement sigin;
		
		public void enteringUsername()
		{
			phoneno.sendKeys("9589070526");
			
			
		}
		public void clickContinue()
		{
			wait.until(ExpectedConditions.visibilityOf(countrycodedropdown));	
			countrycodedropdown.click();
			wait.until(ExpectedConditions.visibilityOf(countrycode));		
			countrycode.click(); 
			submit.click();
		}
		public void enteringPasspwrd()
		{
			wait.until(ExpectedConditions.visibilityOf(passwordDisplay));		
			password.sendKeys("Welcome@123");
		}
		public void clickSiginin()
		{
			sigin.click();
		}
		public LoginPage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
	
	
}
