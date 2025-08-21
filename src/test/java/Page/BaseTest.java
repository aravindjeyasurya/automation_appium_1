package Page;

import android.FormPage;
import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utilities.utils;

import java.io.File;
import java.net.URI;
import java.time.Duration;

public class BaseTest extends utils {
    public AndroidDriver driver;
    public AppiumDriverLocalService service;
    public FormPage formPage;

    @BeforeClass
    public void ConfigureAppium() throws Exception {
        service = new AppiumServiceBuilder().withAppiumJS(new File("C://Users//kisho//AppData//Roaming//npm//node_modules//appium//build//lib//main.js"))
                .withIPAddress("127.0.0.1").usingPort(4723).build();
        service.start();

        if(service.isRunning()){
            System.out.println("Appium server started successfully");
        }else{
            System.out.println("Failed to start Appium server");
        }

        /*ProcessBuilder builder = new ProcessBuilder("cmd.exe","/c","appium");
        builder.redirectErrorStream(true);
        Process process = builder.start();*/
//Thread.sleep(10000);
        waitForAppiumServer(5);
       /* BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));driver.quit();
        String line;
        while((line = reader.readLine())!=null){
            System.out.println("[Appium] "+ line);
        }*/
        //Android driver
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("TestDevice");
        options.setChromedriverExecutable("D://Downloads//chromedriver-win64//chromedriver-win64//chromedriver.exe");
//        options.setApp("D://Intellij_Workspace//api-auto//src//test//resources//ApiDemos-debug.apk");
        options.setApp("D://Intellij_Workspace//automation_appium_1//src//main//resources//General-Store.apk");

         driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        formPage = new FormPage(driver);
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
        //server stop
        service.stop();
    }

}
