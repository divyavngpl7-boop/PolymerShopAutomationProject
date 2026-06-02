package testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.CartPage;
import pageObjects.CheckOutPage;
import pageObjects.HomePage;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductListPage;

public class EndToEndTest extends BaseClass{
HomePage hp;
ProductListPage plp;
ProductDetailsPage pdp;
CartPage cp;
CheckOutPage cop;


@BeforeMethod
public void objectCreation()
{
	hp=new HomePage(driver);
	plp=new ProductListPage(driver);
	pdp=new ProductDetailsPage(driver);
	cp=new CartPage(driver);
	cop=new CheckOutPage(driver);
}
	@Test
	public void verifyEndToEndFlow() throws InterruptedException
	{	
	hp.clickMensOuterwearMenu();	
	plp.clickFirstProduct();
	pdp.clickAddToCart();
	pdp.clickViewCart();
	cp.clickCheckout();
	cop.enterEmail("divya@gmail.com");
	cop.enterPhone("9876543210");
	cop.enterAddress("Lotus villa,Kochi");
	cop.enterCityName("kochi");
	cop.enterPostalCode("690103");
	cop.selectCountry("Canada");
	cop.enterStatwName("Kerala");

	cop.enterCardHolderName("Divya");
	cop.enterCardNumber("4242 4242 4242 4242");
	cop.selectExpiryMonth("Jul");
	cop.selectExpiryYear("2025");
	cop.enterCVV("123");
	cop.clickPlaceOrder();
	Assert.assertTrue(cop.isOrderPlacedSuccessfully());
	System.out.println("Succefull message is verified");
	cop.clickFinishButton();
	 cop.clickFinishButton();

	    Assert.assertTrue(cop.isNavigatedToHomePage());
}
}