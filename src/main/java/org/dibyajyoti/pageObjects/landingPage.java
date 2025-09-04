package org.dibyajyoti.pageObjects;

import DibyajyotiRoy.abstarctComponents.abstarctComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import java.time.Duration;

public class landingPage extends abstarctComponent {

    WebDriver driver;

    public  landingPage(WebDriver driver){
        //Intitalization
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    //WebElement userEmail = driver.findElement(By.id("userEmail"));
    //PageFactory
    @FindBy(id="userEmail")
    WebElement userEmail;
    // This in runtime will be like line 16 so no need to write the all things manually

    @FindBy(id="userPassword")
    WebElement Password;


    @FindBy(id="login")
    WebElement userLogin;

    @FindBy(css = "[class*='flyInOut']")
    WebElement errorMessage;

    public productCatalog loginApplication(String email, String password){
        userEmail.sendKeys(email);
        Password.sendKeys(password);
        userLogin.click();
        //This is action method
        productCatalog productLog = new productCatalog(driver);
        return productLog;
    }

    public void goTo(){

        driver.manage().window().maximize();

        driver.get("https://www.google.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.navigate().to("https://rahulshettyacademy.com/client/#/auth/login");
    }

    public String getErrorMessage(){
        visibilityOfWebElementToBeAppear(errorMessage);
        return errorMessage.getText();
    }

}
