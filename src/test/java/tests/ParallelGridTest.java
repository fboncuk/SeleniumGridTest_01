package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.URL;

public class ParallelGridTest {

    @Parameters("browser")
    @Test
    public void testGoogle(String browser) throws Exception {
        URL hubUrl = new URL("http://192.168.2.3:4444"); // Grid hub IP

        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(browser); // "chrome" veya "firefox"

        WebDriver driver = new RemoteWebDriver(hubUrl, capabilities);

        driver.get("https://www.google.com");
        System.out.println(browser + " Class: ParallelGridTest - Başlık: " + driver.getTitle());

        Thread.sleep(10000);
        driver.quit();
    }
}