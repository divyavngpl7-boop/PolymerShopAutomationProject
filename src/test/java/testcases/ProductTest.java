package testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import pageObjects.ProductListPage;

public class ProductTest extends BaseClass {

	@DataProvider(name="categories")
	public Object[][] getCategories()
	{
		return new Object[][]
				{
			{"Men's Outerwear"},
			{"Ladies Outerwear"},
			{"Men's T-Shirts"},
			{"Ladies T-Shirts"}
				};
	}
@Test
public void  verifyProductListPage()
{
	HomePage hp=new HomePage(driver);
	hp.clickMensOuterwearMenu();
	ProductListPage productPage=new ProductListPage(driver);
	Assert.assertTrue(productPage.isProductListpageDisplayed());
	System.out.println("Product List page displayed successfully");
	}

@Test(dataProvider="categories")
public void verifyProductsDisplayed(String category)
{
	driver.get("https://shop.polymer-project.org/");
	HomePage hp= new HomePage(driver);
	hp.clickCategoryMenu(category);
	ProductListPage plp=new ProductListPage(driver);
	int count=plp.getProductCount();
	System.out.println("Product count is: " + count);
	Assert.assertTrue(count>0);
	System.out.println(category + "Products displayed successfully");
	
}
@Test(dataProvider="categories") 
public void verifyCategoryImageDisplayed(String category) throws InterruptedException
{
	HomePage hp=new HomePage(driver);
	hp.clickCategoryMenu(category);
	ProductListPage plp=new ProductListPage(driver);
	Assert.assertTrue(plp.isCategoryImageDisplayed());
	System.out.println(category + "image displayed succesfully");
	driver.navigate().back();
	
}

	

@Test(dataProvider="categories")
public void getCategoryHeading(String category) throws InterruptedException
{
	HomePage hp=new HomePage(driver);
	hp.clickCategoryMenu(category);
	
	ProductListPage plp=new ProductListPage(driver);
	String heading=plp.categoryHeadingDisplay();
	System.out.println("Category Heading :" + heading);
	
	Assert.assertEquals(heading, category); //Exact validation
	System.out.println(category + "heading verified succesfully");
	driver.navigate().back();
}
@Test(dataProvider="categories")
public void getItemCount(String category) throws InterruptedException
{
	HomePage hp=new HomePage(driver);
	hp.clickCategoryMenu(category);
	
	ProductListPage plp=new ProductListPage(driver);
	String count=plp.itemCountDisplay();
	System.out.println("Product count:" + count);
	
	Assert.assertTrue(count.contains("items")); //partial validation
	System.out.println(category + "Product count verified successfully");
	driver.navigate().back();

}

@Test(dataProvider="categories")
public void verifyFirstProductNameandPrice(String category) throws InterruptedException
{
	HomePage hp=new HomePage(driver);
	hp.clickCategoryMenu(category);
	
	ProductListPage plp=new ProductListPage(driver);
	
	String name=plp.getFirstProductName();
	
	String price= plp.getFirstProductPrice();
	System.out.println("Product name:" + name);
	System.out.println("Product price:" + price);
	
	Assert.assertFalse(name.isEmpty()); //check whether the string is empty
	Assert.assertFalse(price.isEmpty());
	
	System.out.println(category + "First product name and price displayed successfully");
	driver.navigate().back();
}
	

	@Test(dataProvider="categories")
	public void verifyFirstProductClick(String category) throws InterruptedException
	{
		
		HomePage hp= new HomePage(driver);
		hp.clickCategoryMenu(category);
		ProductListPage plp=new ProductListPage(driver);
		plp.clickFirstProduct();
		Assert.assertTrue(driver.getCurrentUrl().contains("/detail/"));
		System.out.println(category + "Firstproduct clicked succesfully");//partial validation
		driver.navigate().back();
		driver.navigate().back();
		
	}

	

}
