package testcases;
import org.openqa.selenium.SearchContext;



import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;

public class HomePageTest extends BaseClass {
	
@Test
public void openHomePage()
{
	String actualtitle=driver.getTitle();
	System.out.println(actualtitle);
	Assert.assertTrue(actualtitle.contains("SHOP"));
	System.out.println("Page title verified succesfully");
}



@Test
public void verifyNavigationMenuDisplay()
{   HomePage hp=new HomePage(driver);

	Assert.assertTrue(hp.getMensOuterwearMenu().isDisplayed());
	
	
	Assert.assertTrue(hp.getLadiesOutewearMenu().isDisplayed());
	
	
	Assert.assertTrue(hp.getMensTshirtsmenu().isDisplayed());
	
	
	Assert.assertTrue(hp.getLadiesTshitsrMenu().isDisplayed());
	
	System.out.println("All Navigation menus displayed succesfully");
	
}
@Test
public void verifyMensOuterwearNavigation()
{
	HomePage hp=new HomePage(driver);
	hp.clickMensOuterwearMenu();
	String currentUrl=driver.getCurrentUrl();
	Assert.assertTrue(currentUrl.contains("mens_outerwear"));
	System.out.println("Mens outerwear page navigated succesfully");
	driver.navigate().back();
}
@Test
public void verifyLadiesOuterwearNavigation()
{
		HomePage hp=new HomePage(driver);
		driver.get("https://shop.polymer-project.org/");
	    hp.clickLadiesOuterwearmenu();
		String currentUrl=driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("ladies_outerwear"));
		System.out.println("Ladies outerwear page navigated succesfully");
	
}
@Test
public void verifyMensTshirtNavigation()
{
		HomePage hp=new HomePage(driver);
		driver.get("https://shop.polymer-project.org/");
		hp.clickMensTshirtsMenu(); 
		String currentUrl=driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("mens_tshirts"));
		System.out.println("Mens Tshirt page navigated succesfully");
	
}
@Test
public void verifyladiesTshirtNavigation()
{
		HomePage hp=new HomePage(driver);
		driver.get("https://shop.polymer-project.org/");
		hp.clickLadiesTshirtsMenu();
		String currentUrl=driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("ladies_tshirts"));
		System.out.println("Ladies Tshirt page navigated succesfully");
		
	
}
@Test
public void verifyMensOuterwearShopNowButton()
{
	
	HomePage hp=new HomePage(driver);
	driver.get("https://shop.polymer-project.org/");
	Assert.assertTrue(hp.getMensOuterwearButton().isDisplayed());
	Assert.assertTrue(hp.getMensOuterwearButton().isEnabled());
	hp.getMensOuterwearButton().click();
	String currentUrl=driver.getCurrentUrl();
	Assert.assertTrue(currentUrl.contains("mens_outerwear"));
	
	System.out.println("Mens outerwear SHOP NOW button flow is verified");
	
}
@Test
public void verifyLadiesOuterwearShopNowButton()
{
	HomePage hp=new HomePage(driver);
	driver.get("https://shop.polymer-project.org/");
	Assert.assertTrue(hp.getladiesOuterwearButton().isDisplayed());
	Assert.assertTrue(hp.getladiesOuterwearButton().isEnabled());
	hp.getladiesOuterwearButton().click();
	String currentUrl=driver.getCurrentUrl();
	Assert.assertTrue(currentUrl.contains("ladies_outerwear"));
	
	System.out.println("Ladies Outerwear SHOP NOW button flow is verified");	
	
}
@Test
public void verifyMensTshirtsShopNowButton()
{
	HomePage hp=new HomePage(driver);
	driver.get("https://shop.polymer-project.org/");
	Assert.assertTrue(hp.getMensTshirtsButton().isDisplayed());
	Assert.assertTrue(hp.getMensTshirtsButton().isEnabled());
	hp.getMensTshirtsButton().click();
	String currentUrl=driver.getCurrentUrl();
	Assert.assertTrue(currentUrl.contains("mens_tshirts"));
	
	System.out.println("Mens Tshirts SHOP NOW button flow is verified");	
	
}
@Test
public void verifyladiesTshirtsShopNowButton()
{
	HomePage hp=new HomePage(driver);
	driver.get("https://shop.polymer-project.org/");
	Assert.assertTrue(hp.getladiesTshirtsButton().isDisplayed());
	Assert.assertTrue(hp.getladiesTshirtsButton().isEnabled());
	hp.getladiesTshirtsButton().click();
	String currentUrl=driver.getCurrentUrl();
	Assert.assertTrue(currentUrl.contains("ladies_tshirts"));
	
	System.out.println("Ladies Tshirts SHOP NOW button flow is verified");	

}
@Test
public void verifyCartIconVisibility()
{
	HomePage hp=new HomePage(driver);
	

    Assert.assertTrue(hp.isCartIconDisplayed());

    System.out.println("Cart icon displayed successfully");
	
}
@Test(priority=99)
public void verifyCartIconClickable()
{
    HomePage hp = new HomePage(driver);

    hp.clickCartIcon();

    Assert.assertTrue(
            driver.getCurrentUrl()
            .contains("cart"));

    System.out.println(
            "Cart icon clickable successfully");
}
@Test
public void verifyCategoryImageDispplayed() throws InterruptedException
{
	HomePage hp=new HomePage(driver);
	
	Assert.assertTrue(hp.isCategoryImageDisplayed(0));
	System.out.println("men's outerwear category image displayed");
	
	Assert.assertTrue(hp.isCategoryImageDisplayed(1));
	System.out.println("Ladies outerwear category image displayed");
	
	Assert.assertTrue(hp.isCategoryImageDisplayed(2));
	System.out.println("Men's Tshirt categoryimage displayed");
	
	Assert.assertTrue(hp.isCategoryImageDisplayed(3));
	System.out.println("LAdies Tsghirts category image displayed");
	
}

}
