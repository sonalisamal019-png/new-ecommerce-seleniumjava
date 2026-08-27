
package com.automation.stepdefinitions;

import com.automation.drivers.DriverFactory;
import com.automation.pages.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.*;
import org.testng.Assert;
import java.io.File;

public class AutomationExerciseSteps {
    private final HomePage homePage = new HomePage(DriverFactory.getDriver());
    private final LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    private final ProductsPage productsPage = new ProductsPage(DriverFactory.getDriver());
    private final CartPage cartPage = new CartPage(DriverFactory.getDriver());

    @Given("the user launches the application")
    public void userLaunchesApplication() {
        homePage.navigateTo("https://automationexercise.com/");
    }

    @Then("the user verifies that the Home page loads successfully")
    public void verifyHomePageLoads() {
        Assert.assertTrue(homePage.isHomeLoaded(), "Home page slider did not load properly.");
    }

    @When("the user navigates to the login page")
    public void navigateToLoginPage() {
        homePage.clickSignupLogin();
    }
    @ Then(" user clicks on testcases")
    public void user_clicks_on_testcases() {
    	 cartPage.proceedToCheckout();
    	//div[@class="panel panel-default"]
 	}

    @And("logs in with valid credentials matching data key {string}")
    public void logsInWithValidCredentials(String dataKey) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(new File("src/test/resources/testdata.json")).get(dataKey);
        loginPage.login(node.get("email").asText(), node.get("password").asText());
    }

    @Then("the user searches for product {string}")
    public void searchForProduct(String productName) throws InterruptedException {
    	Thread.sleep(1000);
        productsPage.searchProduct(productName);
    }

    @And("applies filters by navigating to the {string} category")
    public void appliesFilters(String category) throws InterruptedException {
    	Thread.sleep(2000);
        productsPage.filterByWomenTops();
    }

    @And("adds the product to the cart")
    public void addsProductToCart() throws InterruptedException {
        productsPage.addFirstProductToCart();
    }

    @Then("the user verifies the cart details are correct")
    public void verifyCartDetails() {
        cartPage.isCartContainerVisible();
    }

    @When("the user proceeds to checkout up to the payment page")
    public void proceedToCheckoutFunnel() {
        cartPage.proceedToCheckout();
        cartPage.clickPlaceOrder();
    }
    @And("user clicks on Products {string}") 
    
    public void clicksproduct(String prod){
    	cartPage.clickProduct(prod);
    }

    @And("logs out from the application")
    public void logsOut() {
        homePage.clickLogout();
    }

    @Then("the user closes the application")
    public void closeApp() {
        // Teardown handled via Hooks
    }
}
