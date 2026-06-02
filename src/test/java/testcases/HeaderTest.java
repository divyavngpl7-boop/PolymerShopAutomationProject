package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.CartPage;
import pageObjects.CheckOutPage;
import pageObjects.HeaderComponentPage;
import pageObjects.HomePage;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductListPage;

public class HeaderTest extends BaseClass {
HomePage hp;
ProductListPage plp;
ProductDetailsPage pdp;
CartPage cp;
CheckOutPage cop;
	@Test
	public void verifyShopButtonNavigation() throws InterruptedException
	{   
		hp=new HomePage(driver);
		plp= new ProductListPage(driver);
		pdp=new ProductDetailsPage(driver);
		
		hp.clickMensOuterwearMenu();
		plp.clickFirstProduct();
		HeaderComponentPage hc = new HeaderComponentPage(driver);
		
		hc.clickShopButton();
		
		Assert.assertEquals(
		        driver.getCurrentUrl(),
		        "https://shop.polymer-project.org/");
		System.out.println("Shop button succesfully navigated to home page");
	}
	@Test
	public void verifyNavigationMenusWorking() throws InterruptedException
	
	{
		hp=new HomePage(driver);
		plp= new ProductListPage(driver);
		pdp=new ProductDetailsPage(driver);
		HeaderComponentPage hc = new HeaderComponentPage(driver);
		
		hp.clickMensOuterwearMenu();
		plp.clickFirstProduct();
		hc.clickLadiesOuterwearmenu();
		Assert.assertTrue(driver.getCurrentUrl().contains("ladies_outerwear"));
		System.out.println("ladies outerwear navigation verified from product details page");
		hc.clickShopButton();
		hp.clickMensOuterwearMenu();
		plp.clickFirstProduct();
		hc.clickMensTshirtsMenu();
		Assert.assertTrue(driver.getCurrentUrl().contains("mens_tshirts"));
		System.out.println("Mens tshirt navigation verified from product details page");
		hc.clickShopButton();
		hp.clickMensOuterwearMenu();
		plp.clickFirstProduct();
		hc.clickLadiesTshirtsMenu();
		Assert.assertTrue(driver.getCurrentUrl().contains("ladies_tshirts"));
		System.out.println("Ladies tshirt navigation verified from product details page");
	}
	
	@Test(priority =99)
	public void verifyCartNavigation() throws InterruptedException
	{
		hp=new HomePage(driver);
		plp= new ProductListPage(driver);
		pdp=new ProductDetailsPage(driver);
		cp = new CartPage(driver);
		cop=new CheckOutPage(driver);
		HeaderComponentPage hc = new HeaderComponentPage(driver);

		hp.clickMensOuterwearMenu();
		plp.clickFirstProduct();
		hc.clickAddToCart();
		
	     pdp.clickAddToCart();
	     pdp.clickCheckout();
	     hc.clickCartIcon();
	     Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
	     System.out.println("cart icon navigation verified from checkout page");
		
	}
	
}
