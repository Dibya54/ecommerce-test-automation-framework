package org.dibyajyoti.stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.dibyajyoti.TestComponents.baseTest;
import org.dibyajyoti.pageObjects.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.IOException;
import java.util.List;

public class stepdefinitionImpl extends baseTest{


    public landingPage land;
    public productCatalog productLog;
    public confirmationPage confirm;

    @Given("I landed on Ecommerce Page")
    public void I_landed_on_Ecommerce_Page() throws IOException {
      land = launchApplication();
    }

    @Given("^Logged in with username (.+) and (.+)$")
    public void Logged_in_with_username_and_password(String username, String password){
         productLog  = land.loginApplication(username, password);
    }

    @When("^I add product (.+) to the Cart$")
    public void I_add_product_productName_to_the_Cart(String productName){
        List<WebElement> products = productLog.productList();

        productLog.addProductToCart(productName);
    }

    @When("^Checkout the (.+) and submit the order$")
    public void checkout_Submit_Order(String productName){

        CartPage cartPage = productLog.goToCartPage();

        Boolean match = cartPage.verifyProductDisplay(productName);

        Assert.assertTrue(match);

        CheckOutPage checkOut = cartPage.goToCheckOut();

        checkOut.selectCountry("India");

        confirm = checkOut.submitOrder();

    }

    @Then("{string} message is displayed on the confirmationPage")
    public void message_Displayed_ConfirmationPage(String string){

        String orderConfirmationMessage = confirm.getConfirmationMessage();
        Assert.assertTrue(orderConfirmationMessage.equalsIgnoreCase(string));
        driver.close();
    }
}
