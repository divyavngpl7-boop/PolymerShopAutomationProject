package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckOutPage {
WebDriver driver;
WebDriverWait wait;
public CheckOutPage(WebDriver driver)
{
	this.driver = driver;
	 wait = new WebDriverWait(driver, Duration.ofSeconds(20));
}
public boolean isCheckOutPageDisplayed()
{
	return driver.getCurrentUrl().contains("checkout");
}
private SearchContext getShopAppShadow()
{
    WebElement shopApp =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("shop-app")));

    return shopApp.getShadowRoot();
}


//private SearchContext getIronPagesShadow()
//{
//    SearchContext shopAppShadow = getShopAppShadow();
//
//    WebElement ironPages =
//            shopAppShadow.findElement(
//                    By.cssSelector("iron-pages"));
//
//    return ironPages.getShadowRoot();
//}

private SearchContext getCheckoutShadow()
{
    SearchContext shopAppShadow = getShopAppShadow();

    WebElement ironPages =
            shopAppShadow.findElement(
                    By.cssSelector("iron-pages"));

    WebElement checkout =
            ironPages.findElement(
                    By.cssSelector("shop-checkout"));

    return checkout.getShadowRoot();
}

public String getPlaceholder(String cssSelector)
{
    SearchContext checkoutShadow = getCheckoutShadow();

    return checkoutShadow
            .findElement(By.cssSelector(cssSelector))
            .getAttribute("placeholder");
}
public void clickOutside()
{
	Actions actions = new Actions(driver);
	actions.moveByOffset(0, 0).click().perform();
}
//------Email Field verification-------
public boolean isEmailVisible()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement emailField = checkoutShadow.findElement(By.cssSelector("#accountEmail"));
	return emailField.isDisplayed();
}
public void enterEmail(String email)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement emailField = checkoutShadow.findElement(By.cssSelector("#accountEmail"));
	emailField.clear();
	emailField.sendKeys(email);
}
public String getEnteredEmail()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement emailField = checkoutShadow.findElement(By.cssSelector("#accountEmail"));
	return emailField.getAttribute("value");
}
public String getEmailErrorMessage()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement error = checkoutShadow.findElement(By.cssSelector("shop-md-decorator"));
	return error.getAttribute("error-message");
}

//---------Phone number Field verification------------------
public boolean isPhonenumberVisible()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement phoneNumberField = checkoutShadow.findElement(By.cssSelector("#accountPhone"));
	return  phoneNumberField.isDisplayed();
}
public void enterPhone(String phone)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement phoneField = checkoutShadow.findElement(By.cssSelector("#accountPhone"));
	phoneField.clear();
	phoneField.sendKeys(phone);
}
public String getEnteredPhoneNumber()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement phoneField = checkoutShadow.findElement(By.cssSelector("#accountPhone"));
	return phoneField.getAttribute("value");
}
public String getPhoneNumberErrorMessage()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement error = checkoutShadow.findElement(By.cssSelector("#accountPhone + shop-md-decorator"));
	return error.getAttribute("error-message");
}
//-----------Address field verification----------
public boolean isAddressFieldVisible()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement addressField = checkoutShadow.findElement(By.cssSelector("#shipAddress"));
	return  addressField.isDisplayed();
}
public void enterAddress(String address)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement addressField = checkoutShadow.findElement(By.cssSelector("#shipAddress"));
	addressField.clear();
	addressField.sendKeys(address);
}
public String getEnteredAddress()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement addressField = checkoutShadow.findElement(By.cssSelector("#shipAddress"));
	return addressField.getAttribute("value");
}
public String getAddressErrorMessage()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement error = checkoutShadow.findElement(By.cssSelector("#shipAddress + shop-md-decorator"));
	return error.getAttribute("error-message");
}
//----------City field verification-----------
public boolean isCityFieldVisible()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cityField = checkoutShadow.findElement(By.cssSelector("#shipCity"));
	return  cityField.isDisplayed();
}
public void enterCityName(String city)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cityField = checkoutShadow.findElement(By.cssSelector("#shipCity"));
	cityField.clear();
	cityField.sendKeys(city);
}
public String getEnteredCityNAme()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cityField = checkoutShadow.findElement(By.cssSelector("#shipCity"));
	return cityField.getAttribute("value");
}
public String getCityErrorMessage()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement error = checkoutShadow.findElement(By.cssSelector("#shipCity + shop-md-decorator"));
	return error.getAttribute("error-message");
}
//...........State field-------------------

public boolean isStateFieldVisible()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement stateField = checkoutShadow.findElement(By.cssSelector("#shipState"));
	return  stateField.isDisplayed();
}
public void enterStatwName(String state)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement stateField = checkoutShadow.findElement(By.cssSelector("#shipState"));
	stateField.clear();
	stateField.sendKeys(state);
}
public String getEnteredStateNAme()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement stateField = checkoutShadow.findElement(By.cssSelector("#shipState"));
	return stateField.getAttribute("value");
}
public String getStateErrorMessage()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement error = checkoutShadow.findElement(By.cssSelector("#shipState + shop-md-decorator"));
	return error.getAttribute("error-message");
}
//------------------postal code--------------------
public boolean isPostalCodeFieldVisible()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement postalcodeField = checkoutShadow.findElement(By.cssSelector("#shipZip"));
	return  postalcodeField.isDisplayed();
}
public void enterPostalCode(String postalcode)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement postalcodeField = checkoutShadow.findElement(By.cssSelector("#shipZip"));
	postalcodeField.clear();
	postalcodeField.sendKeys(postalcode);
}
public String getEnteredPostalCode()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement postalCodeField = checkoutShadow.findElement(By.cssSelector("#shipZip"));
	return postalCodeField.getAttribute("value");
}
public String getPostalErrorMessage()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement error = checkoutShadow.findElement(By.cssSelector("#shipZip + shop-md-decorator"));
	return error.getAttribute("error-message");
}

//----------------Country Drop down------------------

//method to verify dropdown displayed
public boolean isCountryDropdownDisplayed()
{
	SearchContext checkoutShadow = getCheckoutShadow();

    WebElement countryDropdown =
            checkoutShadow.findElement(By.id("shipCountry"));

	return countryDropdown.isDisplayed();
}
//method to verify Country dropdown enabled
public boolean isCountryDropdownEnabled()
{
	SearchContext checkoutShadow = getCheckoutShadow();

    WebElement countryDropdown =
            checkoutShadow.findElement(By.id("shipCountry"));

	return countryDropdown.isEnabled();
}

//method to select country by visible text
public void selectCountry(String country)
{
    SearchContext checkoutShadow = getCheckoutShadow();

    WebElement countryDropdown =
            checkoutShadow.findElement(By.id("shipCountry"));

    Select select = new Select(countryDropdown);

    select.selectByVisibleText(country);
}
//method to get selected country

public String getSelectedCountry()
{
	 SearchContext checkoutShadow = getCheckoutShadow();

	    WebElement countryDropdown =
	            checkoutShadow.findElement(By.id("shipCountry"));

	    Select select = new Select(countryDropdown);
	    return select.getFirstSelectedOption().getText();
}
//method to get all dropdown options

public List<WebElement> getAllCountries()
{

	 SearchContext checkoutShadow = getCheckoutShadow();

	    WebElement countryDropdown =
	            checkoutShadow.findElement(By.id("shipCountry"));

	    Select select = new Select(countryDropdown);
	    return select.getOptions();
}

//------------Check box verification--------------

public boolean isBillingCheckboxSelected()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement checkbox = checkoutShadow.findElement(By.id("setBilling"));
	
	
	return checkbox.isSelected();
}
public void clickBillinAddressCheckbox()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement checkbox = checkoutShadow.findElement(By.id("setBilling"));
	checkbox.click();
}

public void enterBillAddress(String address)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement billaddress = checkoutShadow.findElement(By.id("billAddress"));
	billaddress.clear();
	billaddress.sendKeys(address);
}

public void enterBillCity(String city)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement billcity = checkoutShadow.findElement(By.id("billCity"));
	billcity.clear();
	billcity .sendKeys(city);
}
public void enterBillState(String state)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement billstate = checkoutShadow.findElement(By.id("billState"));
	billstate.clear();
	billstate .sendKeys(state);
}

public void enterBillPostalCode(String postalcode)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement billpostalcode = checkoutShadow.findElement(By.id("billZip"));
	billpostalcode.clear();
	billpostalcode .sendKeys(postalcode);
}




//-----------------Payment method--------------------------------

//Card holder name 
public boolean isCardHolderNameDisplayed()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cardholdername = checkoutShadow.findElement(By.id("ccName"));
	return cardholdername.isDisplayed();
}
public void enterCardHolderName(String name)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cardholdername = checkoutShadow.findElement(By.id("ccName"));
	cardholdername.clear();
	cardholdername.sendKeys(name);
}
public String getCardHolderName()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cardholdername = checkoutShadow.findElement(By.id("ccName"));
	return cardholdername.getAttribute("value");
}
public String getCardHolderNameErrorMessage()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement error = checkoutShadow.findElement(By.cssSelector("shop-md-decorator[error-message='Invalid Cardholder Name']"));
	return error.getAttribute("error-message");
}

// Card Number
public boolean isCardNumberFieldDisplayed()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cardnumber = checkoutShadow.findElement(By.id("ccNumber"));
	return cardnumber.isDisplayed();
}
public void enterCardNumber(String number)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cardnumber = checkoutShadow.findElement(By.id("ccNumber"));
	cardnumber.clear();
	cardnumber.sendKeys(number);
}
public String getCardNumber()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cardnumber = checkoutShadow.findElement(By.id("ccNumber"));
	return cardnumber.getAttribute("value");
}
public String getCardNumberErrorMessage()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement error = checkoutShadow.findElement(By.cssSelector
			           ("shop-md-decorator[error-message='Invalid Card Number']"));
	return error.getAttribute("error-message");
}

//Expiry month dropdown
//dropdown visibility
public boolean isExpiryMonthDropdownVisible()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expirymonthdropdown = checkoutShadow.findElement(By.id("ccExpMonth"));
	return expirymonthdropdown.isDisplayed();
}

// dropdown enable
public boolean isexpiryMonthDropdownEnabled()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expirymonthdropdown = checkoutShadow.findElement(By.id("ccExpMonth"));
	return expirymonthdropdown.isEnabled();
}

//get default selected month
public String getDefaultExpiryMonth()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expirymonthdropdown = checkoutShadow.findElement(By.id("ccExpMonth"));
	Select month=new Select(expirymonthdropdown);
	return month.getFirstSelectedOption().getText();
}

//get all dropdown options
public List<WebElement> getExpiryMonthOptions()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expirymonthdropdown = checkoutShadow.findElement(By.id("ccExpMonth"));
	Select month=new Select(expirymonthdropdown);
	return month.getOptions();
	
}
//select month
public void selectExpiryMonth(String monthName)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expirymonthdropdown = checkoutShadow.findElement(By.id("ccExpMonth"));
	Select month=new Select(expirymonthdropdown);
	month.selectByVisibleText(monthName);
}
//Get currently selected month
public String getSelectedExpiryMonth()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expirymonthdropdown = checkoutShadow.findElement(By.id("ccExpMonth"));
	Select month=new Select(expirymonthdropdown);
	return month.getFirstSelectedOption().getText();
}
//get all options count
public List<WebElement> getallMonths()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expirymonthdropdown = checkoutShadow.findElement(By.id("ccExpMonth"));
	Select month=new Select(expirymonthdropdown);
	return month.getOptions();
}
//method for  all options selectable

public boolean isAllOptionsSelectable()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expirymonthdropdown = checkoutShadow.findElement(By.id("ccExpMonth"));
	Select month=new Select(expirymonthdropdown);
	List<WebElement> allMonths =month.getOptions();
	for (int i=0; i< allMonths.size();i++)
	{
		month.selectByIndex(i);
		String selectedMonth = month.getFirstSelectedOption().getText();
		System.out.println("Selected month: " +selectedMonth);
		if(!selectedMonth.equals(allMonths.get(i).getText()))
		{
			return false;
		}
	}
		return true;
	}

// methods for Expiry year

//dropdown visibility
public boolean isExpiryYearDropdownVisible()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expiryyeardropdown = checkoutShadow.findElement(By.id("ccExpYear"));
	return expiryyeardropdown.isDisplayed();
}

//dropdown enable
public boolean isexpiryYearDropdownEnabled()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expiryyeardropdown = checkoutShadow.findElement(By.id("ccExpYear"));
	return expiryyeardropdown.isEnabled();
}

//get default selected month
public String getDefaultExpiryYear()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expiryyeardropdown = checkoutShadow.findElement(By.id("ccExpYear"));
	Select year=new Select(expiryyeardropdown);
	return year.getFirstSelectedOption().getText();
}
//get all dropdown options
public List<WebElement> getExpiryYearOptions()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expiryyeardropdown = checkoutShadow.findElement(By.id("ccExpYear"));
	Select year=new Select(expiryyeardropdown);
	return year.getOptions();
	
}
//select year
public void selectExpiryYear(String Year)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expiryyeardropdown = checkoutShadow.findElement(By.id("ccExpYear"));
	Select year=new Select(expiryyeardropdown);
	year.selectByVisibleText(Year);
}

//Get currently selected month
public String getSelectedExpiryYear()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expiryyeardropdown = checkoutShadow.findElement(By.id("ccExpYear"));
	Select year=new Select(expiryyeardropdown);
	return year.getFirstSelectedOption().getText();
}

//get all options count
public List<WebElement> getallYears()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expirymonthdropdown = checkoutShadow.findElement(By.id("ccExpMonth"));
	Select month=new Select(expirymonthdropdown);
	return month.getOptions();
}
//method for  all options selectable

public boolean isAllYearOptionsSelectable()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement expiryyeardropdown = checkoutShadow.findElement(By.id("ccExpYear"));
	Select year=new Select(expiryyeardropdown);
	List<WebElement> allyears = year.getOptions();
	for (int i=0; i< allyears.size();i++)
	{
		year.selectByIndex(i);
		String selectedyear = year.getFirstSelectedOption().getText();
		System.out.println("Selected year: " + selectedyear);
		if(!selectedyear.equals(allyears.get(i).getText()))
		{
			return false;
		}
	}
		return true;
	}

//method for CVV

public boolean isCVVFieldVisibleAndEnabled()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cvvfield = checkoutShadow.findElement(By.id("ccCVV"));	
	return cvvfield.isDisplayed() && cvvfield.isEnabled();
}
public void enterCVV(String cvv)
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cvvfield = checkoutShadow.findElement(By.id("ccCVV"));	
	cvvfield.clear();
	cvvfield.sendKeys(cvv);
}

public String getCVV()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement cvvfield = checkoutShadow.findElement(By.id("ccCVV"));	
	return cvvfield.getAttribute("value");
}
public String getCVVErrorMessage()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement error = checkoutShadow.findElement(By.cssSelector
			           ("shop-md-decorator[error-message='Invalid CVV']"));
	return error.getAttribute("error-message");
}


//---order summary section methods

public boolean isOrderSummaryVisible()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement ordersummary = checkoutShadow.findElement(By.cssSelector("h2"));	
	return ordersummary.isDisplayed();
}

public String getProductName()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement productname= checkoutShadow.findElement(By.cssSelector(".order-summary-row .flex"));
	return productname.getText();
}
public String getProductPrice()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement productprice= checkoutShadow.findElement(By.cssSelector(".order-summary-row div:nth-child(2)"));
	return productprice.getText();
}

public String getTotalAmount()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement totalamount= checkoutShadow.findElement(By.cssSelector(".total-row div:nth-child(2)"));
	return  totalamount.getText();
}
//----place order button-----
public boolean isPlaceOrderButtonVisibleAndEnabled()
{
	SearchContext checkoutShadow = getCheckoutShadow();
	WebElement placeorderbutton= checkoutShadow.findElement(By.id("submitBox"));
	return placeorderbutton.isDisplayed();
}

public void clickPlaceOrder()
{
    SearchContext checkoutShadow = getCheckoutShadow();

    WebElement placeOrder =
            checkoutShadow.findElement(
                    By.id("submitBox"));

    placeOrder.click();

    System.out.println("Place order clicked");
}


public boolean isOrderPlacedSuccessfully()
{
    try
    {
        SearchContext checkoutShadow = getCheckoutShadow();

        System.out.println("Checkout shadow accessed");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement thankYou =
                wait.until(driver ->
                {
                    try
                    {
                        WebElement element =
                                checkoutShadow.findElement(
                                        By.cssSelector(
                                                "header[state='success'] h1"));

                        if(element.isDisplayed())
                        {
                            return element;
                        }

                        return null;
                    }
                    catch(Exception e)
                    {
                        return null;
                    }
                });

        System.out.println("Message = " + thankYou.getText());

        return thankYou.getText()
                .trim()
                .equalsIgnoreCase("Thank you");
    }
    catch(Exception e)
    {
        e.printStackTrace();
        return false;
    }
}
public void clickFinishButton()
{
    SearchContext checkoutShadow = getCheckoutShadow();

    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement finishButton =
            wait.until(driver ->
                    checkoutShadow.findElement(
                            By.cssSelector(
                                    "header[state='success'] a")));

    JavascriptExecutor js =
            (JavascriptExecutor) driver;

    js.executeScript("arguments[0].click();",
            finishButton);
}
public boolean isNavigatedToHomePage()
{
	return driver.getCurrentUrl()
.contains("shop");
	}

////-------------clear all fields---------------
//public void clearAllFields()
//{
//	 SearchContext checkoutShadow = getCheckoutShadow();
//	 checkoutShadow.findElement(By.cssSelector("#accountEmail")).clear();
//	 checkoutShadow.findElement(By.cssSelector("#accountPhone")).clear();
//	 checkoutShadow.findElement(By.cssSelector("#shipAddress")).clear();
//	 checkoutShadow.findElement(By.cssSelector("#shipCity")).clear();
//	 checkoutShadow.findElement(By.cssSelector("#shipState")).clear();
//	 checkoutShadow.findElement(By.cssSelector("#shipZip")).clear();
//	 checkoutShadow.findElement(By.cssSelector("#accountEmail")).clear();
//	 checkoutShadow.findElement(By.cssSelector("#accountEmail")).clear();
//	 checkoutShadow.findElement(By.cssSelector("#accountEmail")).clear();
//}

}

