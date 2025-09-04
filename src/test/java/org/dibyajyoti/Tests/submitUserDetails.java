package org.dibyajyoti.Tests;


import org.apache.commons.io.FileUtils;
import org.dibyajyoti.TestComponents.baseTest;
import org.dibyajyoti.pageObjects.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class submitUserDetails extends baseTest {

    String productName = "ADIDAS ORIGINAL";

    @Test(dataProvider = "getData", groups = {"Purchase"})
    public void submitOrder(HashMap<String, String> input) throws IOException {

     productCatalog productLog  = land.loginApplication(input.get("email"), input.get("password"));


        List<WebElement> products = productLog.productList();

        productLog.addProductToCart(input.get("productName"));

        CartPage cartPage = productLog.goToCartPage();

        Boolean match = cartPage.verifyProductDisplay(input.get("productName"));

        Assert.assertTrue(match);

        CheckOutPage checkOut = cartPage.goToCheckOut();

        checkOut.selectCountry("India");

        confirmationPage confirm = checkOut.submitOrder();

        String orderConfirmationMessage = confirm.getConfirmationMessage();
        Assert.assertTrue(orderConfirmationMessage.equalsIgnoreCase("Thankyou for the order."));

    }

    @Test(dependsOnMethods = {"submitOrder"})
    public void orderHistoryTest(){

        productCatalog productLog  = land.loginApplication("dj544@gmail.com", "Dibyajyoti@123");
        OrderPage orderPage = productLog.goToOrderPage();
        Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
    }



    @DataProvider
    public Object[][] getData(){

  List<HashMap<String, String>> data = getJsonDataToMap(new File(System.getProperty("user.dir")+
                "\\src\\test\\java\\org\\dibyajyoti\\data\\PurchaseOrder.json"), StandardCharsets.UTF_8);
        return new Object[][] {{data.get(0)}, {data.get(1)}};
    }

    //        HashMap<String, String> map = new HashMap<>();
//        map.put("email", "dj544@gmail.com");
//        map.put("password", "Dibyajyoti@123");
//        map.put("productName", "ADIDAS ORIGINAL");
//
//        HashMap<String, String> map1 = new HashMap<>();
//        map1.put("email", "dibya589@gmail.com");
//        map1.put("password", "Abcd@123");
//        map1.put("productName", "ZARA COAT 3");
}

