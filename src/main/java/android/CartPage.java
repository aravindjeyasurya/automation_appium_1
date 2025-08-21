package android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.AndroidActions;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class CartPage extends AndroidActions {
    AndroidDriver driver;
    public CartPage(AndroidDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    @AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
    private List<WebElement> pricesProduct;
    @AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
    private WebElement totalAmt ;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Terms Of Conditions']")
    private WebElement tocTitle;
    @AndroidFindBy(xpath = "//android.widget.Button[@text='CLOSE']")
    private WebElement tocCloseBtn;
    @AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
    private WebElement termsBtn;
    @AndroidFindBy(className = "android.widget.CheckBox")
    private  WebElement checkbox;
    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
    private WebElement proceedBtn;

    Double sum=0.0;
    public void validateProductPrice() {
        for (int i = 0; i < pricesProduct.size(); i++){
            sum+= Double.parseDouble ( pricesProduct.get(i).getText().substring(1));
        }
        Assert.assertEquals(sum,Double.parseDouble(totalAmt.getText().substring(1)),"Product prices sum is incorrect");
    }
    public void verifyTermsConditions(){
        longPressAction(termsBtn);
        Assert.assertTrue(tocTitle.isDisplayed(), "Terms of Conditions title not opened");
        tocCloseBtn.click();
//        Assert.assertFalse(tocTitle.isDisplayed(), "Terms of Conditions title should not be opened");
    }
    public void clickCheckbox(){
        checkbox.click();
    }
    public Android_WebView clickProceedBtn() throws InterruptedException {
        proceedBtn.click();
        Thread.sleep(4000);

        return new Android_WebView(driver);

    }



}
