package com.anuradha.automation.abstractDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Purchase extends AbstractComponent{
    WebDriver dr;
    public Purchase(WebDriver dr){
        super(dr);
        this.dr=dr;
        PageFactory.initElements(dr, this);
    }

    @FindBy(xpath = "//*[@id=\"productProperties\"]/div[4]/button")

    WebElement AddCart;
    @FindBy(xpath ="//*[@id=\"checkOutPopUp\"]" )

    WebElement checkout;

   @FindBy(xpath="//*[@id=\"next_btn\"]")
   WebElement NextButton;

   @FindBy(xpath="//*[@id=\"paymentMethod\"]/div/div[1]/div[1]/input")
   WebElement SafePay;




    @FindBy(name = "safepay_username")
    WebElement userforOrder;

   @FindBy(xpath="//*[@id=\"paymentMethod\"]/div/div[2]/sec-form/sec-view[2]/div/input")
   WebElement OrderPass;

    @FindBy(xpath="//*[@id=\"pay_now_btn_SAFEPAY\"]")
   WebElement Pay;
    By loaderLocator = By.cssSelector("div.loader");

    @FindBy(xpath ="//*[@id=\"orderPaymentSuccess\"]/h2/span")
    WebElement ConfirmText;




    public void AddItaamtoCart(){
        WebElementtobeAppear(AddCart);
    AddCart.click();
    }
    public void CheckoutMyItem(){
        WebElementtobeAppear(checkout);
        checkout.click();
        WebElementtobeAppear(NextButton);
        NextButton.click();

    }
    public void OrderForm(String UserName, String password){



        WebElementtobeAppear(userforOrder);


        javaScriptClick(SafePay);


        userforOrder.clear();
        userforOrder.sendKeys(UserName);
        OrderPass.clear();
        OrderPass.sendKeys(password);

        // 5. Final Submission
        WebElementtobeClickable(Pay);
        Pay.click();


    }
    public String ConfirmationText(){
        waitForLoaderToDisappear(loaderLocator);
        WebElementtobeAppear(ConfirmText);
        String confirmation=ConfirmText.getText();
        return confirmation;

    }
    }
