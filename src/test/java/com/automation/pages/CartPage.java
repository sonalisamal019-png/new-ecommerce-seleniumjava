package com.automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {
    private final By cartItemsTable = By.id("cart_info_table");
    private final By cart = By.xpath("//i[@class='fa fa-shopping-cart']");
    private final By proceedToCheckoutBtn = By.xpath("//a[text()='Proceed To Checkout']" );
    private final By TestCases = By.xpath("//a[text()='Test Cases']/i");
    private final By placeOrderBtn = By.xpath("//a[contains(@href, '/payment')]");
    private final By modalshow = By.xpath("//div[@class='modal show']");
    private final By continueshopping = By.xpath("//button[text()='Continue Shopping']");
    private final By alltests = By.xpath("//div[@class='panel panel-default']");
   String text = "Test Case 3: Login User with incorrect email and password";
   private final By contactus = By.xpath("//a[@href='/contact_us']");
   private final By searchprod = By.xpath("//input[@id='search_product']");
   private final By products =By.xpath("//a[@href='/products']");
   private final By searchbutton =By.xpath("//button[@id='submit_search']");
   private final By stext =By.xpath("//div[@class='overlay-content']/p");
   private final By searchtext =By.xpath("//div[@class='productinfo text-center']/p");
   private final By viewprod =By.xpath("//a[text()='View Product']");
    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartContainerVisible() {
        return isDisplayed(modalshow);
        
       
    }
    public void clickProduct(String top) {
        click(products);
        writeText(searchprod,top);
        click(searchbutton);
        for(WebElement serchtxt:driver.findElements(stext)) {
        if(serchtxt.getText().equals(top)) {
        	click(viewprod);
        }
        }
    }

    public void proceedToCheckout() {
    	click(continueshopping);
    	 click(cart);
        click(proceedToCheckoutBtn);
    }
    public void clickTestcases() {
        click(TestCases);
      List<WebElement> ggg =findelements(alltests);
      for(WebElement test:ggg) {
    	  if(test.getText().equalsIgnoreCase(text)) {
    		  
    		  test.click();
    	  }
    	  
      }
    }
    public void clickContactus() {
        click(contactus);
    }
    public void clickPlaceOrder() {
        click(placeOrderBtn);
    }
}

