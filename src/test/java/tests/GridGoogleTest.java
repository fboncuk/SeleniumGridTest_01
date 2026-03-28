package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.URL;

public class GridGoogleTest {

//    @Parameters("browser")
//    @Test
//    public void testGoogleGrid(@Optional("chrome") String browser) throws Exception {

    @Parameters("browser")
    @Test
    public void testGoogleGrid(String browser) throws Exception {

        WebDriver driver;
        URL hubUrl = new URL("http://192.168.2.3:4444");

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            driver = new RemoteWebDriver(hubUrl, options);

        } else if (browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            driver = new RemoteWebDriver(hubUrl, options);

        } else {
            throw new RuntimeException("Browser tanınmadı: " + browser);
        }

        driver.get("https://www.google.com");
        System.out.println(browser + " GridGoogleTest - Başlık: " + driver.getTitle());

        Thread.sleep(10000);
        driver.quit();
    }
}