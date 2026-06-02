package testcases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductListPage;

public class ProductDetailsTest extends BaseClass {
	//ProductDetailsPage pdp;
//@BeforeClass
//public void setupProductPage() throws InterruptedException
//{
//	driver.get("https://shop.polymer-project.org/");
//	HomePage hp =new HomePage(driver);
//	hp.clickCategoryMenu("Men's Outerwear");
//	ProductListPage plp=new ProductListPage(driver);
//	plp.clickFirstProduct();
//	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//	wait.until(ExpectedConditions.urlContains("detail"));
//   pdp= new ProductDetailsPage(driver);	
//	
//	
//	
//}

	//helper method
	private ProductDetailsPage goToProductDetailsPage() throws InterruptedException
	{
		driver.get("https://shop.polymer-project.org/");
		HomePage hp =new HomePage(driver);
		hp.clickCategoryMenu("Men's Outerwear");
		ProductListPage plp=new ProductListPage(driver);
		plp.clickFirstProduct();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("detail"));
	    return new ProductDetailsPage(driver);
	}
	@Test
	public void verifyProductTitle() throws InterruptedException
	{
		ProductDetailsPage pdp=goToProductDetailsPage();
	    String title = pdp.getProductTitle();
	    System.out.println("Product Title=" + title);
	    String ExpectedTitle= "Men's Tech Shell Full-Zip";
	    Assert.assertEquals(title,ExpectedTitle);
	    System.out.println("Product title verified succesfully");
	}
	@Test
	public void verifyProductPrice() throws InterruptedException
	{
		
		ProductDetailsPage pdp=goToProductDetailsPage();
	    String price = pdp.getProductPrice();
	    System.out.println("Product Price=" + price);
	    String ExpectedPrice= "$50.20";
	    Assert.assertEquals(price,ExpectedPrice);
	    System.out.println("Product price verified succesfully");
	}
	@Test
	public void verifyProductImage() throws InterruptedException
	{
		ProductDetailsPage pdp=goToProductDetailsPage();

	    boolean status =
	            pdp.isProductImageVisible();

	    Assert.assertTrue(status);

	    System.out.println("Product image verified successfully");
	}
	@Test
	public void verifyDropdownVisibility() throws InterruptedException
	{
		ProductDetailsPage pdp=goToProductDetailsPage();

		boolean status = pdp.isSizeDropdownVisible();
		Assert.assertTrue(status);
		System.out.println("Dropdown visibility verified");
	}
	
	@Test
	public void verifySizeDropdown() throws InterruptedException
	{
		ProductDetailsPage pdp=goToProductDetailsPage();
		    //print all dropdown values
		    pdp.printAllSizes();
		    
		    //verify all sizes
		    
		    Assert.assertTrue(pdp.isSizeAvailable("XS"));
		    Assert.assertTrue(pdp.isSizeAvailable("S"));
		    Assert.assertTrue(pdp.isSizeAvailable("M"));
		    Assert.assertTrue(pdp.isSizeAvailable("L"));
		    Assert.assertTrue(pdp.isSizeAvailable("XL"));
		    
		  
		    //validate all sizes
		    
		    pdp.validateAllSizes();
		    
		    
		    
	}
	@Test
	public void verifyQuantityDropdown() throws InterruptedException
	{   
		
		    ProductDetailsPage pdp=goToProductDetailsPage();
		    //print all dropdown values
		    pdp.printAllquantity();
		    
		    //verify all sizes
		    
		    Assert.assertTrue(pdp.isQuantityAvailable("1"));
		    Assert.assertTrue(pdp.isQuantityAvailable("2"));
		    Assert.assertTrue(pdp.isQuantityAvailable("3"));
		    Assert.assertTrue(pdp.isQuantityAvailable("4"));
		    Assert.assertTrue(pdp.isQuantityAvailable("5"));
		    
		  
		    //validate all sizes
		    
		    pdp.validateAllQuantities();
		    
	  
}
	@Test
	public void verifyDescriptionDisplayed() throws InterruptedException
	{
		   ProductDetailsPage pdp=goToProductDetailsPage();
		    String actualDescription =
					pdp.getDescription();
		    
		    Assert.assertTrue(
					actualDescription.contains("100% polyester"),
					"Description text is incorrect"
			);

			System.out.println("Description verified successfully");
		
	}
	@Test(priority=1)
	public void verifyCartNotificationCount() throws InterruptedException
	{
	    ProductDetailsPage pdp = goToProductDetailsPage();
        
	    
	    // capture count before adding
	    int beforeCount = pdp.getCartCount();

	    System.out.println("Cart count before add = " + beforeCount);

	    // add product
	    pdp.clickAddToCart();

	    // wait for popup
	    Assert.assertTrue(pdp.isCartPopupVisible());

	    // capture updated count
	    int afterCount = pdp.getCartCount();

	    System.out.println("Cart count after add = " + afterCount);

	    // validate count increment
	    Assert.assertEquals(afterCount, beforeCount + 1);

	    System.out.println("Cart notification count verified successfully");
	}
	@Test(priority=2)
	public void verifyAddToCart() throws InterruptedException
	{
		ProductDetailsPage pdp=goToProductDetailsPage();
		Assert.assertTrue(pdp.isAddToCartButtonVisibility());
		System.out.println("AddToCart button displayed successfully");
		Assert.assertTrue(pdp.isAddToCartButtonClickable());
		System.out.println("AddToCart Button is enabled");
		pdp.clickAddToCart();
		
		Assert.assertTrue(pdp.isCartPopupVisible());
		System.out.println("Cart popup displayed successfully");
		pdp.closeCartPopup();
		System.out.println("Popup closed successfully");
	}
	
	
	
	@Test(priority=3)
public void verifyViewCartButton() throws InterruptedException
{
    ProductDetailsPage pdp=goToProductDetailsPage();
		
	//openCartPopup();
	pdp.clickAddToCart();
	Assert.assertTrue(pdp.isCartPopupVisible());
	pdp.clickViewCart();
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	wait.until(ExpectedConditions.urlContains("cart"));
	Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
	System.out.println("ViewCart working successfully");
	
}
	

@Test(priority=4)
public void verifyCheckoutButton() throws InterruptedException
{
    

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    ProductDetailsPage pdp=goToProductDetailsPage();

   // openCartPopup();

    pdp.clickAddToCart();

    Assert.assertTrue(pdp.isCartPopupVisible());

    pdp.clickCheckout();

    wait.until(ExpectedConditions.urlContains("checkout"));

    Assert.assertTrue(driver.getCurrentUrl().contains("checkout"));

    System.out.println("Checkout working successfully");
}
	}