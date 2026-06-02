package testcases;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.CartPage;
import pageObjects.CheckOutPage;
import pageObjects.HomePage;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductListPage;

public class CheckOutTest extends BaseClass {
	HomePage hp;
	ProductListPage plp;
	ProductDetailsPage pdp;
	CartPage cp;
	CheckOutPage cop;
	String cartTotal;
	@BeforeClass
	public void setupCheckoutPage() throws InterruptedException
	{
		driver.get("https://shop.polymer-project.org/");
	    hp =new HomePage(driver);
		hp.clickCategoryMenu("Men's Outerwear");
		 plp=new ProductListPage(driver);
		plp.clickFirstProduct();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("detail"));
	    pdp= new ProductDetailsPage(driver);
		pdp.clickAddToCart();
		Assert.assertTrue(pdp.isCartPopupVisible());
		pdp.clickViewCart();
		wait.until(ExpectedConditions.urlContains("cart"));
	    cp=new CartPage(driver);
	    cartTotal= cp.getTotal();
	    cp.clickCheckout();
	    wait.until(ExpectedConditions.urlContains("checkout"));
	    cop=new CheckOutPage(driver);
	   
	    
	   
		
	}
//	BeforeMethod
//	public void refreshCheckOutPage()
//	{
//		driver.navigate().refresh();
//		cop.new CheckOutPage(driver);
//	}
	@Test(priority=1)
	public void verifyCheckoutPageLoaded()
	{
	    Assert.assertTrue(cop.isCheckOutPageDisplayed());
	    System.out.println("Checkout page loaded successfully");
	}
	
	@Test(priority=2)
	public void verifyplaceHolder()
	{
		Assert.assertEquals(
			    cop.getPlaceholder("input[id='accountEmail']"),
			    "Email");
		System.out.println("Email placeholder is verified");
		
		Assert.assertEquals(cop.getPlaceholder("input[id='accountPhone']"), "Phone Number");
		System.out.println("Phone number placeholder is verified");
		
	}
	
	@Test(priority=3)
	public void verifyMandatoryFieldValidation()
	{
		cop.clickPlaceOrder();
		Assert.assertEquals(cop.getEmailErrorMessage(),"Invalid Email");
		Assert.assertEquals(cop.getPhoneNumberErrorMessage(),"Invalid Phone Number");
		Assert.assertEquals(cop.getAddressErrorMessage(), "Invalid Address");
		Assert.assertEquals(cop.getCityErrorMessage(), "Invalid City");
		Assert.assertEquals(cop.getStateErrorMessage(), "Invalid State/Province");
		Assert.assertEquals(cop.getPostalErrorMessage(), "Invalid Zip/Postal Code");
		Assert.assertEquals(cop.getCardHolderNameErrorMessage(), "Invalid Cardholder Name");
		Assert.assertEquals(cop.getCardNumberErrorMessage(),"Invalid Card Number");
		Assert.assertEquals(cop.getCVVErrorMessage(),"Invalid CVV");
	    driver.navigate().refresh();
		System.out.println("Mandatory field validations verified");
	}
	//----email verification----
	@Test(priority=4)
	public void verifyEmailfield()
	{
		Assert.assertTrue(cop.isEmailVisible());
		System.out.println("Email field is visible");
		cop.enterEmail("divya@gmail.com");
		Assert.assertEquals(cop.getEnteredEmail(), "divya@gmail.com");
		System.out.println("valid email verified successfully");
		
	}
	@Test(priority=5)
	public void verifyInvalidEmail()
	{
		cop.enterEmail("abc");
		cop.clickOutside();
		Assert.assertEquals(cop.getEmailErrorMessage(), "Invalid Email");
		System.out.println("Invalid email error message verified successfully");
	}
	
	//Phone number verification---------
	@Test(priority=6)
	public void verifyPhoneNumberfield()
	{
		Assert.assertTrue(cop.isPhonenumberVisible());
		System.out.println("Phone number field is visible");
		cop.enterPhone("9876543210");
		Assert.assertEquals(cop.getEnteredPhoneNumber(), "9876543210");
		System.out.println("valid phone number verified successfully");
		
	}
	
	@Test(priority=7)
	public void verifyInvalidPhoneNumber()
	{

	    cop.enterPhone("123");
	    cop.clickOutside();

	    cop.enterAddress("LotusVilla,kochi");
		Assert.assertEquals(cop.getPhoneNumberErrorMessage(), "Invalid Phone Number");
		System.out.println("Invalid phone number error message verified successfully");
	}
	
	//-------Address verification-----------
	@Test(priority=7)
	public void verifyAddressField()
	{
		Assert.assertTrue(cop.isAddressFieldVisible());
		System.out.println("Address field is visible");
		cop.enterAddress("Lotus Villa,kochi");
		Assert.assertEquals(cop.getEnteredAddress(), "Lotus Villa,kochi");
		System.out.println("valid Address verified successfully");
		
	}
	@Test(priority=8)
	public void verifyInvalidAddress()
	{

	    cop.enterAddress("1234");
	    cop.clickOutside();
		Assert.assertEquals(cop.getAddressErrorMessage(), "Invalid Address");
		System.out.println("Invalid Address error message verified successfully");
	}
	//-------City Field verification-------------
	@Test(priority=9)
	public void verifyCityNameField()
	{
		Assert.assertTrue(cop.isCityFieldVisible());
		System.out.println("City field is visible");
		cop.enterCityName("kochi");
		Assert.assertEquals(cop.getEnteredCityNAme(), "kochi");
		System.out.println("valid city name verified successfully");
		
	}
//-------------State field-------------------

@Test(priority=10)
public void verifyStateNameField()
{
	Assert.assertTrue(cop.isStateFieldVisible());
	System.out.println("State field is visible");
	cop.enterCityName("Kerala");
	Assert.assertEquals(cop.getEnteredCityNAme(), "Kerala");
	System.out.println("State name verified successfully");
	
}
//-------------postal code field-------------------

@Test(priority=11)
public void verifyPostalCodefield()
{
	Assert.assertTrue(cop.isPostalCodeFieldVisible());
	System.out.println("postalCode field is visible");
	cop.enterPostalCode("610520");
	Assert.assertEquals(cop.getEnteredPostalCode(), "610520");
	System.out.println("Postalcode verified successfully");
	
}

//-------------Country dropdown-------------------
@Test(priority=12)
public void verifyCountryDropdown()
{
	//verify dropdown displayed
	
	Assert.assertTrue(cop.isCountryDropdownDisplayed());
	
	//verify dropdown enabled
	Assert.assertTrue(cop.isCountryDropdownEnabled());
	
	//verify default country
	Assert.assertEquals(cop.getSelectedCountry(), "United States");
	
	//select canada
	cop.selectCountry("Canada");
	
	//verify selected country
	Assert.assertEquals(cop.getSelectedCountry(), "Canada");
	
	//print all countries
	
	List<WebElement> countries=cop.getAllCountries();
	for(WebElement country:countries)
	{
		System.out.println(country.getText());
		
	}
}

//-----------Checkbox verification----------
@Test(priority=13)
public void verifyBillingAddressCheckbox()
{
    // verify displayed
   // Assert.assertTrue(cop.isBillingCheckboxDisplayed());

    boolean beforeClick=cop.isBillingCheckboxSelected();
    System.out.println("Before click= " + beforeClick);
    
    
    // click checkbox
    cop.clickBillinAddressCheckbox();

    boolean afterClick = cop.isBillingCheckboxSelected();
    System.out.println("After Click =" + afterClick);
    // verify checked after click
   Assert.assertNotEquals(beforeClick, afterClick);

   
}
@Test(priority=14)
public void verifyDiffBillingAddress()
{
	cop.enterBillAddress("LittleFlower,Tvm");
	cop.enterBillCity("TVM");
	cop.enterBillState("Kerala");
	cop.enterBillPostalCode("87654");
	
	
}
@Test(priority=15)
public void verifyCardHolderName()
{
	Assert.assertTrue(cop.isCardHolderNameDisplayed());
	System.out.println("Cardholder name field is visible");
	cop.enterCardHolderName("Divya");
	
	Assert.assertEquals(cop.getCardHolderName(), "Divya");
	System.out.println("Cardholder name field varified succesfully");
}

//Card verification
@Test(priority=16)
public void verifyCardNumber()
{
	Assert.assertTrue(cop.isCardNumberFieldDisplayed());
	System.out.println("Cardnumber field is visible");
	
	cop.enterCardNumber("4242 4242 4242 4242");
	
	Assert.assertEquals(cop.getCardNumber(), "4242 4242 4242 4242");
	System.out.println("Cardnumber varified succesfully");
}
@Test(priority=17)
public void verifyInvalidCardNumber()
{
	cop.enterCardNumber("123");
	cop.clickOutside();
	Assert.assertEquals(cop.getCardNumberErrorMessage(), "Invalid Card Number");
	System.out.println("Invalid CardNumber error message verified successfully");
}

//-------Expiry Months dropdown
@Test(priority=18)
public void verifyExpiryMonthdropDown()
{
	Assert.assertTrue(cop.isExpiryMonthDropdownVisible());
	
	Assert.assertTrue(cop.isexpiryMonthDropdownEnabled());
	
	Assert.assertEquals(cop.getDefaultExpiryMonth(), "Jan");
	
	cop.selectExpiryMonth("May");
	Assert.assertEquals(cop.getSelectedExpiryMonth(), "May");
	
	//verify all options count and all options selectable
	Assert.assertEquals(cop.getallMonths().size(), 12);
	
	Assert.assertTrue(cop.isAllOptionsSelectable());
	
}
@Test(priority=19)
public void verifyExpirYyears()
{
	Assert.assertTrue(cop.isExpiryYearDropdownVisible());
	
	Assert.assertTrue(cop.isexpiryYearDropdownEnabled());
	
	Assert.assertEquals(cop.getDefaultExpiryYear(), "2016");
	
	cop.selectExpiryYear("2025");
	Assert.assertEquals(cop.getSelectedExpiryYear(), "2025");
	
	Assert.assertTrue(cop.isAllYearOptionsSelectable());;
}

@Test(priority=20)
public void verifyCvvField()
{
	Assert.assertTrue(cop.isCVVFieldVisibleAndEnabled());
	
	cop.enterCVV("123");
	
	Assert.assertEquals(cop.getCVV(),"123");
}

//verify order summary sections

@Test(priority=21)
public void verifyOrderSummaryDetails() 
{
	Assert.assertTrue(cop.isOrderSummaryVisible());
	Assert.assertEquals(cop.getProductName(), "Men's Tech Shell Full-Zip");
	Assert.assertEquals(cop.getProductPrice(), "$50.20");
	
	Assert.assertEquals(cop.getTotalAmount(), "$50.20");
	
}

//---------------verify cart total and checkout total is same


@Test(priority=22)
public void verifyCartAndCheckoutTotal() throws InterruptedException
{   
//	hp.clickMensOuterwearMenu();
//	plp.clickFirstProduct();
//	pdp.clickAddToCart();
//	String cartTotal= cp.getTotal();
//	System.out.println("Cart Total=" + cartTotal);
	
	//cp.clickCheckout();
	String checkoutTotal=cop.getTotalAmount();
	Assert.assertEquals(checkoutTotal,cartTotal);
	System.out.println("cart total and checkout total are matching");
}



@Test(priority = 23)
public void verifySuccessfulOrderPlacement() {
	cop.enterEmail("divya@gmail.com");
	cop.enterPhone("9876543210");
	cop.enterAddress("Lotus villa,Kochi");
	cop.enterCityName("kochi");
	cop.enterPostalCode("690103");
	cop.selectCountry("Canada");
	cop.enterStatwName("Kerala");
	cop.enterBillAddress("LittleFlower,Tvm");
	cop.enterBillCity("TVM");
	cop.enterBillState("Kerala");
	cop.enterBillPostalCode("87654");	
	cop.enterCardHolderName("Divya");
	cop.enterCardNumber("4242 4242 4242 4242");
	cop.selectExpiryMonth("Jul");
	cop.selectExpiryYear("2025");
	cop.enterCVV("123");
	cop.clickPlaceOrder();
	Assert.assertTrue(cop.isOrderPlacedSuccessfully());
	System.out.println("Succefull message is verified");
	cop.clickFinishButton();
	
}
@Test(dependsOnMethods = "verifySuccessfulOrderPlacement")
public void verifyFinishButtonNavigation()
{
    cop.clickFinishButton();

    Assert.assertTrue(cop.isNavigatedToHomePage());
}
}

