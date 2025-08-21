package android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import utils.AndroidActions;
import utils.MobileWebBaseTest;

import java.util.List;

public class MobileWebTest extends MobileWebBaseTest {

    @Test
    public void browserTest() throws InterruptedException {
        driver.get("http://google.com");
        System.out.println("Title"+ driver.getTitle());
        driver.findElement(By.name("q")).sendKeys("Testing appium");
        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
        Thread.sleep(4000);
    }

}
