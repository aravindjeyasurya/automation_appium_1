package utilities;

import com.google.common.collect.ImmutableMap;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;

import java.net.HttpURLConnection;
import java.net.URL;

public class utils {
    public static void waitForAppiumServer(int timeoutSeconds) throws Exception {
        int waited = 0;
        while (waited < timeoutSeconds) {
            try {
                HttpURLConnection connection = (HttpURLConnection) new URL("http://127.0.0.1:4723/status").openConnection();
                connection.setConnectTimeout(2000);
                connection.connect();

                if (connection.getResponseCode() == 200) {
                    System.out.println("✅ Appium server is ready.");
                    return;
                }
            } catch (Exception ignored) {
                Thread.sleep(1000);
                waited++;
            }
        }
        throw new RuntimeException("❌ Appium server did not become ready in " + timeoutSeconds + " seconds.");
    }

}
