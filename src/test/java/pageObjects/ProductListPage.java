package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductListPage {

	WebDriver driver;
	

	public ProductListPage(WebDriver driver)
	{ 
		this.driver=driver;
	}
	public boolean isProductListpageDisplayed()
	{
		return driver.getCurrentUrl().contains("mens_outerwear");
	}

	
public int getProductCount()
	{

	
	
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		 WebElement shopApp = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(
		                    By.cssSelector("shop-app")));

		    SearchContext shopAppShadow = shopApp.getShadowRoot();

		    // shop-list
		    WebElement shopList = wait.until(driver ->
		            shopAppShadow.findElement(By.cssSelector("shop-list")));

		    // shop-list shadow root
		    SearchContext shopListShadow = shopList.getShadowRoot();

		    // wait until products are loaded
		    wait.until(driver ->
		            shopListShadow.findElements(
		                    By.cssSelector("ul.grid > li")).size() > 0);

		    // get products
		    List<WebElement> products = shopListShadow.findElements(
		            By.cssSelector("ul.grid > li"));

		    return products.size();
		

	

	}
	public boolean isCategoryImageDisplayed() throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement shopApp = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.cssSelector("shop-app")));
		SearchContext shadow1 = shopApp.getShadowRoot();

		WebElement shopList = wait.until(driver ->
		        shadow1.findElement(
		                By.cssSelector("shop-list[name='list']")));

		Thread.sleep(2000);

		SearchContext shadow2 = shopList.getShadowRoot();	
		

		WebElement categoryimage=shadow2.findElement(By.cssSelector("shop-image"));
		return categoryimage.isDisplayed();
		
	}
	
	
		
	
	public String categoryHeadingDisplay() throws InterruptedException
	{

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement shopApp = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.cssSelector("shop-app")));
		SearchContext shadow1 = shopApp.getShadowRoot();

		WebElement shopList = wait.until(driver ->
		        shadow1.findElement(
		                By.cssSelector("shop-list[name='list']")));

		Thread.sleep(2000);

		SearchContext shadow2 = shopList.getShadowRoot();
		WebElement heading= shadow2.findElement(By.cssSelector("header h1"));
		
		String headingText=heading.getText();
		
		
		return headingText;
	}
	public String itemCountDisplay() throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement shopApp = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.cssSelector("shop-app")));
		SearchContext shadow1 = shopApp.getShadowRoot();

		WebElement shopList = wait.until(driver ->
		        shadow1.findElement(
		                By.cssSelector("shop-list[name='list']")));

		Thread.sleep(2000);

		SearchContext shadow2 = shopList.getShadowRoot();
		WebElement itemCount= shadow2.findElement(By.cssSelector("header span"));
		
		String countText=itemCount.getText();
		
		
		return countText;
	}
	
	
	public void clickFirstProduct() throws InterruptedException
	{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement shopApp = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.cssSelector("shop-app")));
		SearchContext shadow1 = shopApp.getShadowRoot();

		WebElement shopList = wait.until(driver ->
		        shadow1.findElement(
		                By.cssSelector("shop-list[name='list']")));

		Thread.sleep(2000);

		SearchContext shadow2 = shopList.getShadowRoot();

		WebElement shopListItem =
		        shadow2.findElement(
		            By.cssSelector("ul.grid li a shop-list-item"));

		SearchContext shadow3 = shopListItem.getShadowRoot();
		
		WebElement shopImage =
		        shadow3.findElement(By.cssSelector("shop-image"));

		SearchContext shadow4 = shopImage.getShadowRoot();

		WebElement image =
		        shadow4.findElement(By.cssSelector("img#img"));
		image.click();
	}
	public String getFirstProductName() throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement shopApp = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.cssSelector("shop-app")));
		SearchContext shadow1 = shopApp.getShadowRoot();

		WebElement shopList = wait.until(driver ->
		        shadow1.findElement(
		                By.cssSelector("shop-list[name='list']")));

		Thread.sleep(2000);

		SearchContext shadow2 = shopList.getShadowRoot();

		WebElement shopListItem =
		        shadow2.findElement(
		            By.cssSelector("ul.grid li a shop-list-item"));

		SearchContext shadow3 = shopListItem.getShadowRoot();
		WebElement productName= shadow3.findElement(By.cssSelector(".title"));
		//System.out.println(productName.getText());
		
		return productName.getText();
	}
	
	public String getFirstProductPrice() throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement shopApp = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.cssSelector("shop-app")));
		SearchContext shadow1 = shopApp.getShadowRoot();

		WebElement shopList = wait.until(driver ->
		        shadow1.findElement(
		                By.cssSelector("shop-list[name='list']")));

		Thread.sleep(2000);

		SearchContext shadow2 = shopList.getShadowRoot();

		WebElement shopListItem =
		        shadow2.findElement(
		            By.cssSelector("ul.grid li a shop-list-item"));

		SearchContext shadow3 = shopListItem.getShadowRoot();
		WebElement productPrice= shadow3.findElement(By.cssSelector(".price"));
		

		
		return productPrice.getText();
	}
	

	
}