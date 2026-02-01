package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
public LoginPage(WebDriver driver) {
	super(driver);
}
@FindBy(xpath="//input[@name=\"email\"]")
WebElement textEmailAdress;
@FindBy(xpath="//input[@name=\"password\"]")
WebElement textPassword;
@FindBy(xpath="//input[@value=\"Login\"]")
WebElement btnLogin;

public void setEmail(String email) {
	textEmailAdress.sendKeys(email);
}
	public void setPassword(String pwd) {
		textPassword.sendKeys(pwd);
	}
	public void clickLogin() {
		btnLogin.click();
	}
}
