package DibyajyotiRoy.abstarctComponents;

import org.dibyajyoti.pageObjects.CartPage;
import org.dibyajyoti.pageObjects.OrderPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class abstarctComponent {

    WebDriver driver;

    public abstarctComponent(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "[routerlink*='cart'] ")
    WebElement cartHeader;

    @FindBy(css = "[routerlink*='myorders'] ")
    WebElement orderHeader;
    public void elementToBeAppear(By findBy){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

    }

    public void visibilityOfWebElementToBeAppear(WebElement findBy){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOf(findBy));

    }

    public CartPage goToCartPage(){
        cartHeader.click();
        CartPage cartpage = new CartPage(driver);
        return cartpage;
    }

    public OrderPage goToOrderPage(){
        orderHeader.click();
        OrderPage orderPage = new OrderPage(driver);
        return orderPage;
    }

    public void elementToBeDisappear(WebElement ele){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOf(ele));

    }
}
