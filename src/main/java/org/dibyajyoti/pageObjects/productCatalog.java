package org.dibyajyoti.pageObjects;

import DibyajyotiRoy.abstarctComponents.abstarctComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;
import java.util.List;

public class productCatalog extends abstarctComponent {

    WebDriver driver;

    public productCatalog(WebDriver driver){
        //Intitalization
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    //WebElement userEmail = driver.findElement(By.id("userEmail"));
    //PageFactory

    @FindBy(css = ".mb-3")
    List<WebElement> products;

    @FindBy(css = ".ng-animating")
    WebElement spinner;

    By productBy = By.cssSelector(".mb-3");
    By addToCart = By.cssSelector(".card-body button:last-of-type");

    By toastMessage = By.cssSelector("#toast-container");

    public List<WebElement> productList(){

        elementToBeAppear(productBy);

        return products;
    }

    public WebElement getProductByName(String productName){



        WebElement prod = productList().stream()
                .filter(product -> product.findElement(By.cssSelector("b"))
                        .getText().trim().equalsIgnoreCase(productName.trim()))
                .findFirst()
                .orElse(null);


        return prod;


    }

    public void addProductToCart(String productName){

        WebElement prod = getProductByName(productName);

        prod.findElement(addToCart).click();

        elementToBeAppear(toastMessage);

        elementToBeDisappear(spinner);
    }




}
