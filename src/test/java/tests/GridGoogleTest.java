package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.URL;

public class GridGoogleTest {
    public static void main(String[] args) throws Exception {
        // Hub URL (senin Grid IP’n)
        URL hubUrl = new URL("http://192.168.2.3:4444");

        // Hangi tarayıcıda çalışacağını belirtiyoruz
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName("chrome"); // veya "firefox"

        // RemoteWebDriver ile hub’a bağlanıyoruz
        WebDriver driver = new RemoteWebDriver(hubUrl, capabilities);

        // Test: Google aç ve başlığı yazdır
        driver.get("https://www.google.com");
        System.out.println("Class: GridGoogleTEst - Sayfa Başlığı: " + driver.getTitle());

        Thread.sleep(10000);
        // Test bitince tarayıcıyı kapat
        driver.quit();
    }
}
