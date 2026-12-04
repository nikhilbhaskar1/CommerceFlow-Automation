package com.commerceflow.utils;
import com.commerceflow.config.Settings;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
public final class DriverFactory {
 private DriverFactory() {}
 public static WebDriver create() {
  ChromeOptions options = new ChromeOptions();
  if (Settings.headless()) options.addArguments("--headless=new", "--window-size=1440,900", "--no-sandbox", "--disable-dev-shm-usage");
  WebDriver driver = new ChromeDriver(options);
  driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
  return driver;
 }
}
