package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class HomePage extends BasePage {
public HomePage (WebDriver driver) {
	super(driver);
}
	
	@FindBy(xpath="//a[@title=\"My Account\"]")
	WebElement lnkMyAccount;
	@FindBy(xpath="//a[@href=\"https://tutorialsninja.com/demo/index.php?route=account/register\"]")
	WebElement lnkRegister;
	@FindBy(xpath="//a[@href=\"https://tutorialsninja.com/demo/index.php?route=account/login\"]")
	WebElement linkLogin;
	
	public void clickMyAccount() {
		 lnkMyAccount.click();
	}
		public void clickRegister() {
			lnkRegister.click();
		}
		
		public void clickLogin() {
			linkLogin.click();
		}
	}
	
	


