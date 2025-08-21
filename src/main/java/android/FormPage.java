package android;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumElementLocatorFactory;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.AndroidActions;

public class FormPage extends AndroidActions {
    AndroidDriver driver;
    public FormPage(AndroidDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    //Locators

    //driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/nameField")).sendKeys("Aravind");
    @AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
    private WebElement nameField;
    @AndroidFindBy(id = "com.androidsample.generalstore:id/radioMale")
    private WebElement radioMale;
    @AndroidFindBy(id = "com.androidsample.generalstore:id/radioFemale")
    private WebElement radioFeMale;
    @AndroidFindBy(id = "com.androidsample.generalstore:id/spinnerCountry")
    private WebElement spinnerCountry;
    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
    private WebElement letShopBtn;

    //method
    public void setNameField(String name){
        nameField.sendKeys(name);
    }
    public void setGender(String gender){
        if(gender.equals("Male"))
            radioMale.click();
        else
            radioFeMale.click();
    }
    public void setCountry(String countryName){
        spinnerCountry.click();
        scrollToText(countryName);
//        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text("+countryName+"));"));
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+countryName+"']")).click();
    }
    public ProductCatalogue clickLetsShopBtn(){
        letShopBtn.click();
       return new ProductCatalogue(driver);
    }
    public void setActivity()
    {
        Activity activity = new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.MainActivity");
        ((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of("intent","com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"));
    }

}
