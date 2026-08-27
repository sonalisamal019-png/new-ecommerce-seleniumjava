package com.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage extends BasePage {
    private final By ViewProduct = By.xpath("//a[@href='/product_details/1']");
    private final By AddCart = By.xpath("//button[@class=\"btn btn-default cart\"]/i");
    private final By searchBar = By.id("search_product");
    private final By searchtop = By.xpath("//div[@class='single-products'][./descendant::p[text()='Blue Top']]" );
    private final By submitSearch = By.id("submit_search");
    private final By womenCategory = By.xpath("//a[@href='#Women']");
    private final By topsSubCategory = By.xpath("//a[@href='/category_products/2']");
    private final By firstProductAddToCart = By.xpath("(//div[@class='productinfo text-center']//a[contains(text(),'Add to cart')])[1]");
    private final By viewCartModalLink = By.xpath("//u[contains(text(),'View Cart')]");
    private final By overlayAddToCartBtn =By.xpath("//div[@class='product-overlay']//p[text()='Blue Top']/following-sibling::a[contains(@class,'add-to-cart')]");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

   public void searchProduct(String productName) {
  	
  	WebElement productWrapper = driver.findElement(By.cssSelector(".single-products"));
  	
  	
   }

    public void filterByWomenTops() {
    	isDisplayed(womenCategory);
        click(womenCategory);
        click(topsSubCategory);
    }

    public void addFirstProductToCart() throws InterruptedException {
       // click(firstProductAddToCart);
      //  click(viewCartModalLink);
    	Thread.sleep(2000);
    	isDisplayed(ViewProduct);
    	
    	click(ViewProduct);
    	WebElement addcart = driver.findElement(AddCart);
    	// 2. Hover over the product to trigger the overlay visibility
    	Actions actions = new Actions(driver);
    	actions.scrollToElement(addcart).perform();

    	click(AddCart);

    }
}
