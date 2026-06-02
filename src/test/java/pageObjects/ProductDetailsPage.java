package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ProductDetailsPage {
WebDriver driver;
public ProductDetailsPage(WebDriver driver)
{
	this.driver=driver;
}
public String getProductTitle()
{
    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement shopApp =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("shop-app")));

    SearchContext shadow1 =
            shopApp.getShadowRoot();

    WebElement detailPage =
            wait.until(driver ->
                    shadow1.findElement(By.cssSelector("shop-detail")));

    // shop-detail shadow root
    SearchContext shadow2 =
            detailPage.getShadowRoot();

    WebElement title =
            wait.until(driver ->
                    shadow2.findElement(By.cssSelector("h1")));

    return title.getText();
}

public String getProductPrice()
{
    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement shopApp =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("shop-app")));

    SearchContext shadow1 =
            shopApp.getShadowRoot();

    WebElement detailPage =
            wait.until(driver ->
                    shadow1.findElement(By.cssSelector("shop-detail")));

    // shop-detail shadow root
    SearchContext shadow2 =
            detailPage.getShadowRoot();

    WebElement price =
            wait.until(driver ->
                    shadow2.findElement(By.cssSelector(".price")));

    return price.getText();
}

public boolean isProductImageVisible()
{
    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(20));

    // shop-app
    WebElement shopApp =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("shop-app")));

    SearchContext shadow1 =
            shopApp.getShadowRoot();

    // shop-detail
    WebElement detailPage =
            wait.until(driver ->
                    shadow1.findElement(
                            By.cssSelector("shop-detail")));

    // wait for shadow root attachment
    wait.until(driver ->

            ((JavascriptExecutor) driver).executeScript(
                    "return arguments[0].shadowRoot != null",
                    detailPage
            ).equals(true)
    );

    SearchContext shadow2 =
            detailPage.getShadowRoot();

    // shop-image
    WebElement shopImage =
            wait.until(driver ->
                    shadow2.findElement(
                            By.cssSelector("shop-image")));

    // IMPORTANT WAIT
    wait.until(driver ->

            ((JavascriptExecutor) driver).executeScript(
                    "return arguments[0].shadowRoot != null",
                    shopImage
            ).equals(true)
    );

    SearchContext shadow3 =
            shopImage.getShadowRoot();

    // actual image
    WebElement image =
            wait.until(driver ->
                    shadow3.findElement(By.cssSelector("img")));

    wait.until(ExpectedConditions.visibilityOf(image));

    return image.isDisplayed();
}

public boolean isSizeDropdownVisible()
{
    WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(15));

    WebElement shopApp =
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("shop-app")));

    SearchContext shadowRoot1 =
            shopApp.getShadowRoot();

    WebElement shopDetail =
            shadowRoot1.findElement(
                    By.cssSelector("shop-detail"));

    // wait until shadow root is attached
    wait.until(driver ->

            ((JavascriptExecutor) driver).executeScript(
                    "return arguments[0].shadowRoot != null",
                    shopDetail
            ).equals(true)
    );

    SearchContext shadowRoot2 =
            shopDetail.getShadowRoot();

    WebElement dropdown =
            shadowRoot2.findElement(
                    By.cssSelector("#sizeSelect"));

    return dropdown.isDisplayed()
            && dropdown.isEnabled();
}

//Method to select size from shadow DOM dropdown


private WebElement getSizeDropdown() {
	
WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));

//method to get dropdown
WebElement shopApp= wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("shop-app")));
SearchContext shadowRoot1=shopApp.getShadowRoot();

WebElement shopDetail = shadowRoot1.findElement(By.cssSelector("shop-detail"));
SearchContext shadowRoot2= shopDetail.getShadowRoot();

WebElement dropDown= shadowRoot2.findElement(By.cssSelector("#sizeSelect"));
return dropDown;
}

//print all sizes
public void printAllSizes()
{
	Select select=new Select(getSizeDropdown());
	List<WebElement> options= select.getOptions();
	System.out.println("Available sizes");
	for(WebElement option : options)
	{
		System.out.println(option.getText());
	}
}


////Verify size available
public boolean isSizeAvailable(String expectedSize)
{
	Select select = new Select(getSizeDropdown());
	List<WebElement> options=select.getOptions();
	for(WebElement option : options)
	{
		String actualSize = option.getText();
		
		if(actualSize.equals(expectedSize))
		{
			return true;
		}
	}
	
		return false;	
}

//selecting each options and verifying them

public void validateAllSizes()
{
	Select select = new Select(getSizeDropdown());
	List<WebElement> options =select.getOptions();
	for(WebElement option : options)
	{
		String expectedSize = option.getText();
		
		//Select each size
		select.selectByVisibleText(expectedSize);
		
		// Get selected size
		String actualSize = select.getFirstSelectedOption().getText();
		
		//validate selected size
		
		Assert.assertEquals(actualSize, expectedSize);
		
		System.out.println("VAlidated Size: " + actualSize);
	}
	
}

private WebElement getQuantityDropdown()
{
	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));

	//method to get dropdown
	WebElement shopApp= wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("shop-app")));
	SearchContext shadowRoot1=shopApp.getShadowRoot();

	WebElement shopDetail = shadowRoot1.findElement(By.cssSelector("shop-detail"));
	SearchContext shadowRoot2= shopDetail.getShadowRoot();

	WebElement dropDown= shadowRoot2.findElement(By.cssSelector("#quantitySelect"));
	return dropDown;
}
//print all quantities
public void printAllquantity()
{
	Select select=new Select(getQuantityDropdown());
	List<WebElement> options= select.getOptions();
	System.out.println("Available quantities");
	for(WebElement option : options)
	{
		System.out.println(option.getText());
	}
}

//select quantity

public void selectQuantity(String quantity)
{
	Select select = new Select(getQuantityDropdown());
  select.selectByVisibleText(quantity);
			
}       
//Get selected quantity

public String getSelectedQuantity()
{
	Select select = new Select(getQuantityDropdown());
	return select.getFirstSelectedOption().getText();
}

//Verify size available
public boolean isQuantityAvailable(String expectedquantity)
{
	Select select = new Select(getQuantityDropdown());
	List<WebElement> options=select.getOptions();
	for(WebElement option : options)
	{
		String actualSize = option.getText();
		
		if(actualSize.equals(expectedquantity))
		{
			return true;
		}
	}
	
		return false;	
}

//selecting each options and verifying them

public void validateAllQuantities()
{
	Select select = new Select(getQuantityDropdown());
	List<WebElement> options =select.getOptions();
	for(WebElement option : options)
	{
		String expectedquantity = option.getText();
		
		//Select each size
		select.selectByVisibleText(expectedquantity);
		
		// Get selected size
		String actualQuantity = select.getFirstSelectedOption().getText();
		
		//validate selected size
		
		Assert.assertEquals(actualQuantity, expectedquantity);
		
		System.out.println("VAlidated Size: " + actualQuantity);
	}
	
}
public String getDescription()
{
	WebDriverWait wait =
			new WebDriverWait(driver, Duration.ofSeconds(10));

	WebElement shopApp =
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("shop-app")));

	SearchContext shadowRoot1 =
			shopApp.getShadowRoot();

	WebElement shopDetail =
			wait.until(driver ->
			shadowRoot1.findElement(By.cssSelector("shop-detail")));
	
	wait.until(driver ->
	{
		try
		{
			shopDetail.getShadowRoot();
			return true;
		}
		catch(Exception e)
		{
			return false;
		}
	});

	SearchContext shadowRoot2 =
			shopDetail.getShadowRoot();

	WebElement description =
			wait.until(driver ->
			shadowRoot2.findElement(By.cssSelector("#desc")));
	wait.until(driver -> description.isDisplayed());

	return description.getText();

	
}
private WebElement getAddToCartButton()
{
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	WebElement shopApp =
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("shop-app")));

	SearchContext shadowRoot1 = shopApp.getShadowRoot();

	WebElement shopDetail =wait.until(driver -> shadowRoot1.findElement(By.cssSelector("shop-detail")));
	
	wait.until(driver -> shopDetail.getShadowRoot() != null);
	SearchContext shadowRoot2= shopDetail.getShadowRoot();
	
	WebElement addToCartBtn= shadowRoot2.findElement(By.cssSelector("shop-button"));
	return addToCartBtn;
}

public boolean isAddToCartButtonVisibility()
{
	return getAddToCartButton().isDisplayed();
}

public boolean isAddToCartButtonClickable()
{
	return getAddToCartButton().isEnabled();
}

public void clickAddToCart()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	WebElement button = wait.until(ExpectedConditions.elementToBeClickable(getAddToCartButton()));
	button.click();
}

private WebElement getCartPopup()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

	WebElement shopApp =
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("shop-app")));

	SearchContext shadowRoot1 = shopApp.getShadowRoot();

	
	WebElement cartPopup= wait.until(driver-> shadowRoot1.findElement(By.cssSelector("shop-cart-modal")));
	return cartPopup;
}

public boolean isCartPopupVisible()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	try {
		WebElement popup = wait.until(ExpectedConditions.visibilityOf(getCartPopup()));
	
	return getCartPopup().isDisplayed();
	}
	catch(Exception e)
	{
		return false;
	}
}
public void closeCartPopup()

{
		WebElement popup =
				getCartPopup();

		SearchContext popupShadowRoot =
				popup.getShadowRoot();

		WebElement closeBtn =
				popupShadowRoot.findElement(
						By.cssSelector("paper-icon-button")
				);

		closeBtn.click();
	
}
private SearchContext getCartPopupShadowRoot()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

	WebElement shopApp =
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("shop-app")));

	SearchContext shadowRoot1 = shopApp.getShadowRoot();

	
	WebElement cartPopup= wait.until(driver -> {
		WebElement popup =shadowRoot1.findElement(By.cssSelector("shop-cart-modal"));
		return popup.isDisplayed()?popup:null;
	});
	return cartPopup.getShadowRoot();
	}

public void clickViewCart()

{
    SearchContext popupShadowRoot = getCartPopupShadowRoot();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement viewCartBtn = wait.until(driver -> {

        WebElement element = popupShadowRoot.findElement(
                By.cssSelector("#viewCartAnchor"));

        return (element.isDisplayed() && element.isEnabled())
                ? element : null;
    });

    // Scroll to element
    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView(true);",
            viewCartBtn);

    // Wait for popup animation
    try {
        Thread.sleep(500);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }

    // JS click
    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();",
            viewCartBtn);
}

public void clickCheckout()

	{
	    SearchContext popupShadowRoot = getCartPopupShadowRoot();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement checkoutBtn = wait.until(driver -> {

	        WebElement element = popupShadowRoot.findElement(
	                By.cssSelector("a[href='/checkout']"));

	        return (element.isDisplayed() && element.isEnabled())
	                ? element : null;
	    });

	    // Scroll to element
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView(true);",
	            checkoutBtn);

	    // Wait for animation
	    try {
	        Thread.sleep(500);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }

	    // JS click
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].click();",
	            checkoutBtn);
	}


//Get cart count from cart icon
public int getCartCount()
{
 WebDriverWait wait =
         new WebDriverWait(driver, Duration.ofSeconds(10));

 // shop-app
 WebElement shopApp =
         wait.until(ExpectedConditions.visibilityOfElementLocated(
                 By.cssSelector("shop-app")));

 SearchContext shadowRoot1 =
         shopApp.getShadowRoot();

 // cart badge
 WebElement cartBadge =
         wait.until(driver ->
                 shadowRoot1.findElement(
                         By.cssSelector(".cart-badge")));

 String badgeText = cartBadge.getText().trim();

 // if cart empty
 if(badgeText.isEmpty())
 {
     return 0;
 }

 return Integer.parseInt(badgeText);
}


}

