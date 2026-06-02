package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class HomePage {
WebDriver driver;
public HomePage(WebDriver driver)
{
	this.driver=driver;
}
public WebElement getMensOuterwearMenu()
{

	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot =shadowHost.getShadowRoot();
	WebElement mensOuterwear=shadowRoot.findElement(By.cssSelector("a[href='/list/mens_outerwear']"));
	return mensOuterwear;
			
}
public WebElement getLadiesOutewearMenu()
{

	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot =shadowHost.getShadowRoot();
	WebElement ladiesOuterwear=shadowRoot.findElement(By.cssSelector("a[href='/list/mens_outerwear']"));
	return ladiesOuterwear;
			
}
public WebElement getMensTshirtsmenu()
{

	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot =shadowHost.getShadowRoot();
	WebElement mensTshirts=shadowRoot.findElement(By.cssSelector("a[href='/list/mens_outerwear']"));
	return mensTshirts;
			
}
public WebElement getLadiesTshitsrMenu()
{

	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot =shadowHost.getShadowRoot();
	WebElement ladiesTshirts=shadowRoot.findElement(By.cssSelector("a[href='/list/mens_outerwear']"));
	return ladiesTshirts;
			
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
public WebElement getMensOuterwearButton()
{
	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot=shadowHost.getShadowRoot();
	WebElement shopNowButton=shadowRoot.findElement(By.cssSelector("a[href='/list/mens_outerwear']"));
	return shopNowButton;
}
public WebElement getladiesOuterwearButton()
{
	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot=shadowHost.getShadowRoot();
	WebElement shopNowButton=shadowRoot.findElement(By.cssSelector("a[href='/list/ladies_outerwear']"));
	return shopNowButton;
}
public WebElement getMensTshirtsButton()
{
	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot=shadowHost.getShadowRoot();
	WebElement shopNowButton=shadowRoot.findElement(By.cssSelector("a[href='/list/mens_tshirts']"));
	return shopNowButton;
}
public WebElement getladiesTshirtsButton()
{
	WebElement shadowHost=driver.findElement(By.cssSelector("shop-app"));
	SearchContext shadowRoot=shadowHost.getShadowRoot();
	WebElement shopNowButton=shadowRoot.findElement(By.cssSelector("a[href='/list/ladies_tshirts']"));
	return shopNowButton;
}

public boolean isCartIconDisplayed()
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

    return cartButton.isDisplayed();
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
public boolean isCategoryImageDisplayed(int index) throws InterruptedException
{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	WebElement shopApp = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	                By.cssSelector("shop-app")));
	SearchContext shadow1 = shopApp.getShadowRoot();

	WebElement shopHome = wait.until(driver ->
	        shadow1.findElement(
	                By.cssSelector("shop-home")));

	Thread.sleep(2000);

	SearchContext shadow2 = shopHome.getShadowRoot();	
	
	List<WebElement> images=shadow2.findElements(By.cssSelector(" shop-image"));
	return images.get(index).isDisplayed();
	
}
	public void clickCategoryMenu(String category)
	{
		switch(category)
		{
		case "Men's Outerwear" : clickMensOuterwearMenu();
		break;
		
		case "Ladies Outerwear" : clickLadiesOuterwearmenu();
		break;
		
		case "Men's T-Shirts" : clickMensTshirtsMenu();
		break;
		
		case "Ladies T-Shirts" : clickLadiesTshirtsMenu();
		break;
		
		}

	}

	}
