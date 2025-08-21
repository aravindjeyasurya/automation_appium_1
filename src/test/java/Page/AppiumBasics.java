package Page;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

public class AppiumBasics extends BaseTest{

    @Test
    public void WifiSettingsName() throws Exception {


        ///UI aut
        driver.findElement(AppiumBy.accessibilityId("Preference")).click();
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
        driver.findElement(AppiumBy.id("android:id/checkbox")).click();
        driver.findElement(AppiumBy.xpath("(//android.widget.RelativeLayout)[2]")).click();

        String alertTpye = driver.findElement(AppiumBy.id("android:id/alertTitle")).getText();

        Assert.assertEquals("WiFi settings", alertTpye, "Wifi Settings title is not present");
        driver.findElement(AppiumBy.id("android:id/edit")).sendKeys("Test Comments");
        driver.findElements(AppiumBy.className("android.widget.Button")).get(1).click();

//        process.destroyForcibly();
    }
}
