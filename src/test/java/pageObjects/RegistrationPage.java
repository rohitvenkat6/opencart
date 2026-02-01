package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage{
	public RegistrationPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//input[@name=\"firstname\"]") 
	WebElement txtFirstName;
	@FindBy(xpath="//input[@name=\"lastname\"]")
	WebElement txtLastName;
	@FindBy(xpath="//input[@name=\"email\"]")
	WebElement txtEmail;
	@FindBy(xpath="//input[@name=\"telephone\"]")
	WebElement txtTelephone;
	@FindBy(xpath="//input[@name=\"password\"]")
	WebElement txtPswd;
	@FindBy(xpath="//input[@name=\"confirm\"]")
	WebElement txtConfirmPwd;
	@FindBy(xpath="//input[@name=\"agree\"]") WebElement checkPolicy;
	@FindBy(xpath="//input[@value=\"Continue\"]") WebElement btnContinue;
	@FindBy(xpath="//h1[text()='Your Account Has Been Created!']") WebElement msgConfirmation;
	public void setFirstName(String fName) {
		txtFirstName.sendKeys(fName);
	}
public void setLastName(String lName) {
	txtLastName.sendKeys(lName);
	}
public void setEmail(String email) {
	txtEmail.sendKeys(email);
}
public void setTelephone(String tel) {
	txtTelephone.sendKeys(tel);
}
public void setPassword(String pwd) {
	txtPswd.sendKeys(pwd);
}
public void setConfirmPwd(String cpwd) {
	txtConfirmPwd.sendKeys(cpwd );
}
public void setPrivacyPolicy() {
	checkPolicy.click();
}
public void clickContinue() {
	btnContinue.click();
}
//public String getConfirmationMsg() {
//	try {
//		return( msgConfirmation.getText());
//	}
//	catch(Exception e) {
//		return(e.getMessage());
//	}
//}
//(or) we can write like this chatgpt code
	public boolean isAccountCreated() {
	    try {
	        return msgConfirmation.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}
}
