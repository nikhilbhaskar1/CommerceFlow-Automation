package com.commerceflow.pages;
import com.commerceflow.config.Settings;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
public class LoginPage {
 private final WebDriver driver;
 private final WebDriverWait wait;
 private final By username = By.id("user-name"), password = By.id("password"), submit = By.id("login-button"), error = By.cssSelector("[data-test='error']");
 public LoginPage(WebDriver driver) { this.driver=driver; this.wait=new WebDriverWait(driver,Duration.ofSeconds(10)); }
 public LoginPage open() { driver.get(Settings.uiUrl()); wait.until(ExpectedConditions.visibilityOfElementLocated(username)); return this; }
 public InventoryPage login(String user, String pass) { driver.findElement(username).sendKeys(user); driver.findElement(password).sendKeys(pass); driver.findElement(submit).click(); return new InventoryPage(driver); }
 public String errorMessage() { return wait.until(ExpectedConditions.visibilityOfElementLocated(error)).getText(); }
}
