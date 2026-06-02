package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HeaderComponentPage {
WebDriver driver;
public HeaderComponentPage(WebDriver driver)
{
	this .driver=driver;
}
public SearchContext getHeaderShadowRoot()
{
	WebElement shopApp=driver.findElement(By.cssSelector("shop-app"));
	return shopApp.getShadowRoot();
}


public WebElement getShopButton()
{
    WebDriverWait wait =
            new WebDriverWait(driver,
                    Duration.ofSeconds(15));

    WebElement shopApp =
            wait.until(
                    ExpectedConditions
                    .presenceOfElementLocated(
                            By.cssSelector("shop-app")));

    SearchContext appShadow =
            shopApp.getShadowRoot();

    WebElement toolbar =
            appShadow.findElement(
                    By.cssSelector("app-toolbar"));

    return toolbar.findElement(
            By.cssSelector(
                    "a[aria-label='SHOP Home']"));
}
public void clickShopButton()
{
	getShopButton().click();
}

public void clickMensOuterwearMenu()
{
	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot =shadowHost.getShadowRoot();
	WebElement mensOuterwear=shadowRoot.findElement(By.cssSelector("a[href='/list/mens_outerwear']"));
	mensOuterwear.click();
	WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(20));

    wait.until(ExpectedConditions.urlContains("mens_outerwear"));
}

public void clickLadiesOuterwearmenu()
{
	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot =shadowHost.getShadowRoot();
	WebElement ladiesOuterwear=shadowRoot.findElement(By.cssSelector("a[href='/list/ladies_outerwear']"));
	ladiesOuterwear.click();
}
public void clickMensTshirtsMenu()
{
	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot =shadowHost.getShadowRoot();
	WebElement mensTshirts=shadowRoot.findElement(By.cssSelector("a[href='/list/mens_tshirts']"));
	mensTshirts.click();
}
public void clickLadiesTshirtsMenu()
{
	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot =shadowHost.getShadowRoot();
	WebElement ladiesTshirts=shadowRoot.findElement(By.cssSelector("a[href='/list/ladies_tshirts']"));
	ladiesTshirts.click();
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
public void clickCartIcon()
{
    WebDriverWait wait =
            new WebDriverWait(driver,
                    Duration.ofSeconds(20));

    WebElement shopApp =
            wait.until(
                    ExpectedConditions
                    .presenceOfElementLocated(
                            By.cssSelector("shop-app")));

    SearchContext shadow1 =
            shopApp.getShadowRoot();

    WebElement toolbar =
            shadow1.findElement(
                    By.cssSelector("app-toolbar"));

    WebElement cartButton =
            toolbar.findElement(
                    By.cssSelector(
                            "a[href='/cart']"));

    cartButton.click();
}

}
