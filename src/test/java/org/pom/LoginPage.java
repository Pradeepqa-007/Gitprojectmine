package org.pom;

import java.util.List;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}	
	
	@CacheLookup
		
	@FindBys({@FindBy(id="email"),@FindBy(xpath="//input[@type='text']")})//And 
	private WebElement txtUsername;
	
	
	@FindAll({@FindBy(id="pass"),@FindBy(xpath="//input[@type='passwor']")}) //OR
	private WebElement txtPassword;
	
	@FindBy(name="login")
	private WebElement btnLogin;
	

	public WebElement getTxtUsername() {
		return txtUsername;
	}

	public WebElement getTxtPassword() {
		return txtPassword;
	}

	public WebElement getBtnLogin() {
		return btnLogin;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//without page factory
//	public static WebElement txtUsername(String value) {
//		WebElement findElement = driver.findElement(By.id(value));
//		return findElement;
//	}
	
	
	

}
