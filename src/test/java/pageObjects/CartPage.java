package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CartPage {
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
	}
	 // ---------------- PAGE DISPLAY ----------------
		public boolean isCartPageDisplayed()
		{
			return driver.getCurrentUrl().contains("cart");
		}


// ---------------- ROOT SHADOW ----------------

public SearchContext getAppShadowRoot()
{
    WebElement shopApp =
            driver.findElement(By.cssSelector("shop-app"));

    return shopApp.getShadowRoot();
}

public SearchContext getCartShadowRoot()
{
    SearchContext appShadow = getAppShadowRoot();

    WebElement cart =
            appShadow.findElement(
                    By.cssSelector("shop-cart[name='cart']"));

    return cart.getShadowRoot();
}

public SearchContext getCartItemShadowRoot()
{
    SearchContext cartShadow = getCartShadowRoot();

    WebElement cartItem =
            cartShadow.findElement(
                    By.cssSelector("shop-cart-item"));

    return cartItem.getShadowRoot();
}
// ---------------- IMAGE ----------------

public boolean isImageDisplayed()
{
    SearchContext itemShadow = getCartItemShadowRoot();

    // locate shop-image
    WebElement shopImage =
            itemShadow.findElement(
                    By.cssSelector("shop-image"));

    // get its shadow root
    SearchContext imageShadow =
            shopImage.getShadowRoot();

    // locate img inside shadow root
    WebElement image =
            imageShadow.findElement(
                    By.cssSelector("#img"));

    return image.isDisplayed();
}

// ---------------- PRODUCT NAME ----------------

public String getProductName()
{
    SearchContext itemShadow = getCartItemShadowRoot();

    WebElement product =
            itemShadow.findElement(
                    By.cssSelector("a[title]"));

    return product.getAttribute("title");
}
// ---------------- QUANTITY DROPDOWN ----------------

public boolean isQuantityDropdownDisplayed()
{
    SearchContext itemShadow = getCartItemShadowRoot();

    WebElement quantity =
            itemShadow.findElement(
                    By.cssSelector("select"));

    return quantity.isDisplayed();
}
//...............Quantity Dropdown selection.............
public void selectQuantity(String qty)
{
    SearchContext itemShadow = getCartItemShadowRoot();

    WebElement quantityDropdown =
            itemShadow.findElement(
                    By.cssSelector("#quantitySelect"));

    Select select = new Select(quantityDropdown);

    select.selectByVisibleText(qty);
}
//-----------verify selected quantity------------
public String getSelectedQuantity()
{
    SearchContext itemShadow = getCartItemShadowRoot();

    WebElement quantityDropdown =
            itemShadow.findElement(
                    By.cssSelector("#quantitySelect"));

    Select select = new Select(quantityDropdown);

    return select.getFirstSelectedOption().getText();
}
//---------Total amount------------------
public String getTotalAmount()
{
    SearchContext cartShadow = getCartShadowRoot();

    WebElement total =
            cartShadow.findElement(
                    By.cssSelector(".subtotal"));

    return total.getText();
}
//---------------- SIZE ----------------

public boolean isSizeDisplayed()
{
    SearchContext itemShadow = getCartItemShadowRoot();

    WebElement size =
            itemShadow.findElement(
                    By.cssSelector(".size"));

    return size.isDisplayed();
}
// ---------------- PRICE ----------------

public String getPrice()
{
    SearchContext itemShadow = getCartItemShadowRoot();

    WebElement price =
            itemShadow.findElement(
                    By.cssSelector(".price"));

    return price.getText();
}
//---------------- TOTAL ----------------

public String getTotal()
{
    SearchContext cartShadow = getCartShadowRoot();

    WebElement total =
            cartShadow.findElement(
                    By.cssSelector(".subtotal"));

    return total.getText();
}

//-------------Product Remove---------------
public void removeProduct()
{
	SearchContext itemShadow=getCartItemShadowRoot();
	WebElement removeBtn=itemShadow.findElement(By.cssSelector(".delete-button"));
	removeBtn.click();
}

public boolean isCartEmpty()
{
	SearchContext cartShadow= getCartShadowRoot();
	List<WebElement> items= cartShadow.findElements(By.cssSelector("shop-cart-item"));
	return items.size()==0;
	
}


//---------------- CHECKOUT ----------------

public void clickCheckout()
{
    SearchContext cartShadow = getCartShadowRoot();

    WebElement checkoutBtn =
            cartShadow.findElement(
                    By.cssSelector("a[href='/checkout']"));

    checkoutBtn.click();
}



}