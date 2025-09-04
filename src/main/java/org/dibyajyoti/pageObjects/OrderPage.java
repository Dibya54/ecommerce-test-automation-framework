package org.dibyajyoti.pageObjects;

import DibyajyotiRoy.abstarctComponents.abstarctComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class OrderPage extends abstarctComponent {

    WebDriver driver;

    @FindBy(css = ".totalRow button")
    WebElement checkOutEle;

    @FindBy(css = "tr td:nth-child(3)")
    List<WebElement> productNames;

    public OrderPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public boolean verifyOrderDisplay(String productName){
        Boolean match = productNames.stream().anyMatch(cartItem -> cartItem.getText().equalsIgnoreCase(productName));
        return match;
    }

}
