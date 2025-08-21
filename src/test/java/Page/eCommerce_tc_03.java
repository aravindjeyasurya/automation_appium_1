package Page;

import android.Android_WebView;
import android.CartPage;
import android.ProductCatalogue;
import org.testng.annotations.Test;

public class eCommerce_tc_03 extends BaseTest{
    @Test
    public void FillForm() throws InterruptedException {
//        FormPage formPage = new FormPage(driver);
//        ProductCatalogue productCatalogue = new ProductCatalogue(driver);

        formPage.setNameField("Aravind");
        formPage.setGender("Male");
        //country
        formPage.setCountry("Brazil");
        /*driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/spinnerCountry")).click();
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Argentina\"));"));
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Argentina']")).click();*/
        ProductCatalogue productCatalogue =  formPage.clickLetsShopBtn();


        //Adding to cart
        productCatalogue.addItemToCart(0);
        productCatalogue.addItemToCart(0);
        CartPage cartPage= productCatalogue.goToCartPage();

        cartPage.validateProductPrice();
        cartPage.verifyTermsConditions();
        cartPage.clickCheckbox();
        Android_WebView androidWebView =  cartPage.clickProceedBtn();
//webview
        androidWebView.checkContext();
        androidWebView.changeContext("webapp");
        androidWebView.performGoogleSearch("appium testing freamwork");
        androidWebView.changeContext("native");

    }
}
