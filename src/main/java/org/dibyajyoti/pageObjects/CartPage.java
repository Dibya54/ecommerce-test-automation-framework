package org.dibyajyoti.pageObjects;

import DibyajyotiRoy.abstarctComponents.abstarctComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends abstarctComponent {

    WebDriver driver;

    @FindBy(css = ".totalRow button")
    WebElement checkOutEle;

    @FindBy(css = ".cartSection h3")
    List<WebElement> cartProducts;

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public boolean verifyProductDisplay(String productName){
        Boolean match = cartProducts.stream().anyMatch(cartItem -> cartItem.getText().equalsIgnoreCase(productName));
        return match;
    }

    public CheckOutPage goToCheckOut(){
        checkOutEle.click();
        return new CheckOutPage(driver);
    }
}
