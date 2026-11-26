package org.sample;

import java.util.Date;

import org.base.BaseClass;
import org.junit.*;
import org.openqa.selenium.WebDriver;
import org.pom.LoginPage;
import org.pom.RegistrationPage;

public class Sample extends BaseClass{

	public static WebDriver driver;
	@BeforeClass
	public static void beforeClass() {
		System.out.println("Before Class");
		driver = browserLaunch("chrome");
		implicitWait(10);
	}
	
	@AfterClass
	public static void afterClass() {
		System.out.println("After Class");
		quit();
	}
	
	@Before
	public void before() {
		System.out.println("Before");
		Date d=new Date();
		System.out.println("Before Test......"+d);
	}
	
	@After
	public void after() {
		System.out.println("After");
		Date d=new Date();
		System.out.println("After Test......"+d);
	}	
	
	@Test
	public void test1() {
		System.out.println("Test1");
		urlLaunch("https://www.facebook.com/");
		//verify url
//		String cu1 = currentUrl();
//		boolean contains = cu1.contains("facebook");
//		//assertTrue
//		Assert.assertTrue("Verify url",contains);

		//assertTrue
		Assert.assertTrue("Verify url",currentUrl().contains("facebook"));
		
		
		LoginPage l=new LoginPage();
		//verify username
		sendKeys(l.getTxtUsername(), "qwerty");
		//assertEquals
		Assert.assertEquals("Verify username","qwerty", getAttribute(l.getTxtUsername()));
		
		//verify password
		sendKeys(l.getTxtPassword(), "1234567");
		Assert.assertEquals("verify password","123456743", getAttribute(l.getTxtPassword()));
		
		click(l.getBtnLogin());
		Assert.assertTrue("Verify invalid login",currentUrl().contains("privacy_mutation_token"));
		System.out.println("I am in invalid page");
		
		
	}
	
	@Test
	public void test2() {
		urlLaunch("https://www.facebook.com/");
		RegistrationPage r=new RegistrationPage();
		click(r.getBtnCreate());
		sendKeys(r.getTxtFirstName(), "Arun");
		sendKeys(r.getTxtLastName(), "Kumar");
		sendKeys(r.getTxtPh(), "9273283723");
		click(r.getBtnsignUp());

	}
	
	
	
	
}
