package android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.PageFactory;
import utils.AndroidActions;

import java.util.Set;

public class Android_WebView extends AndroidActions {
    AndroidDriver driver;
    public Android_WebView(AndroidDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
    public void checkContext() throws InterruptedException {
        Thread.sleep(15000);
        Set<String> contexts = driver.getContextHandles();
        System.out.println("###CONTEXT###");
        for(String cName: contexts){
            System.out.println(cName);
        }
    }
    public void changeContext(String type) throws InterruptedException {

        if(type.equals("webapp"))
            driver.context("WEBVIEW_com.androidsample.generalstore");
        else
            driver.context("NATIVE_APP");
    }
    public void performGoogleSearch(String search){
//        waitForElement(driver.findElement(By.xpath("//a[@aria-label='Sign in']")));
        driver.findElement(By.name("q")).sendKeys(search);
        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
//        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
        driver.pressKey(new KeyEvent(AndroidKey.BACK));

    }
}
