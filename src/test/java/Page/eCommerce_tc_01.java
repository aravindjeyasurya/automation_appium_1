package Page;

import android.Android_WebView;
import android.CartPage;
import android.FormPage;
import android.ProductCatalogue;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.google.common.cache.Cache;
import io.appium.java_client.AppiumBy;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class eCommerce_tc_01 extends BaseTest{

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

//        Assert.fail();
    }
}
