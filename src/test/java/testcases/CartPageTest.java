package testcases;

import java.time.Duration;


import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductListPage;

public class CartPageTest extends BaseClass {
	CartPage cp;
	@BeforeClass
	public void setupCartPage() throws InterruptedException
	{
		driver.get("https://shop.polymer-project.org/");
		HomePage hp =new HomePage(driver);
		hp.clickCategoryMenu("Men's Outerwear");
		ProductListPage plp=new ProductListPage(driver);
		plp.clickFirstProduct();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("detail"));
		ProductDetailsPage pdp= new ProductDetailsPage(driver);
		pdp.clickAddToCart();
		Assert.assertTrue(pdp.isCartPopupVisible());
		pdp.clickViewCart();
		wait.until(ExpectedConditions.urlContains("cart"));
		cp=new CartPage(driver);
		
	}
	
	
@Test
public void verifyCartpage()
{
	Assert.assertTrue(cp.isCartPageDisplayed());
	System.out.println("CartPage displayed successfully");
	
}
// ---------------- IMAGE ----------------
@Test 
public void verifyImageDisplayed()
{
	 Assert.assertTrue(cp.isImageDisplayed());

     System.out.println("Image displayed successfully");
}


// ---------------- PRODUCT NAME ----------------
@Test
public void verifyProductName()
{
	String product = cp.getProductName();

    System.out.println(product);

    Assert.assertEquals(product,"Men's Tech Shell Full-Zip");
    System.out.println("Productname verified successfully");
}



//-----------------Quantity Dropdown-------------------
@Test
public void verifyquantityDropDown()
{
	 Assert.assertTrue(cp.isQuantityDropdownDisplayed());

     System.out.println("Quantity dropdown displayed");
}

//-------------Quantity selection----------------------
@Test
public void verifyQuantitySelection()
{
	{
	    cp.selectQuantity("2");

	    String selectedQty =
	            cp.getSelectedQuantity();

	    System.out.println("Selected quantity = "
	            + selectedQty);

	    Assert.assertEquals(selectedQty, "2");
	}
}
//-----------------TotalPrice Update----------------
@Test
public void verifyTotalUpdated()
{
    cp.selectQuantity("2");

    String total = cp.getTotalAmount();

    System.out.println("Updated Total = "
            + total);

    Assert.assertTrue(total.contains("100.40"));
}

@Test
public void verifySizeDisplayed()
{
	 Assert.assertTrue(cp.isSizeDisplayed());

     System.out.println("Size displayed");
}
@Test
public void verifypriceDisplayed()
{
	 String price = cp.getPrice();

     System.out.println(price);

     Assert.assertFalse(price.isEmpty());
}

@Test(priority =99 )
public void  verifyProductRemoval()
{
	cp.removeProduct();
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(driver -> cp.isCartEmpty());
	Assert.assertTrue(cp.isCartEmpty());
	System.out.println("Product removed successfully");
}

@Test(priority = 98)
public void verifyCheckoutButton()
{
	cp.clickCheckout();

    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.urlContains("checkout"));

    Assert.assertTrue(driver.getCurrentUrl()
            .contains("checkout"));

    System.out.println("Checkout successfull");	
   driver.navigate().back();
 //  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
   wait.until(ExpectedConditions.urlContains("cart"));
}
}
