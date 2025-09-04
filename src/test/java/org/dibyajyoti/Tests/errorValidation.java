package org.dibyajyoti.Tests;


import org.dibyajyoti.TestComponents.Retry;
import org.dibyajyoti.TestComponents.baseTest;
import org.dibyajyoti.pageObjects.CartPage;
import org.dibyajyoti.pageObjects.CheckOutPage;
import org.dibyajyoti.pageObjects.confirmationPage;
import org.dibyajyoti.pageObjects.productCatalog;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class errorValidation extends baseTest {

    @Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
    public void loginErrorValidation() throws IOException {


        String productName = "ADIDAS ORIGINAL";

        land.loginApplication("dj524@gmail.com", "Dibyajyoti@123");

         Assert.assertEquals("Incorrect email or password.", land.getErrorMessage());

    }

    @Test
    public void productErrorValidation() throws IOException {


        String productName = "ADIDAS ORIGINAL";

        productCatalog productLog  = land.loginApplication("dj544@gmail.com", "Dibyajyoti@123");

        List<WebElement> products = productLog.productList();

        productLog.addProductToCart(productName);

        CartPage cartPage = productLog.goToCartPage();

        Boolean match = cartPage.verifyProductDisplay("Anything");

        Assert.assertFalse(match);



    }
}

