package com.commerceflow.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class CheckoutPage {
 private final WebDriver driver;
 private final WebDriverWait wait;
 public CheckoutPage(WebDriver driver) { this.driver=driver; wait=new WebDriverWait(driver,Duration.ofSeconds(10)); }
 public CheckoutPage enterCustomer(String first,String last,String zip) {
  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name"))).sendKeys(first);
  driver.findElement(By.id("last-name")).sendKeys(last);
  driver.findElement(By.id("postal-code")).sendKeys(zip);
  driver.findElement(By.id("continue")).click(); return this;
 }
 public String finishOrder() {
  wait.until(ExpectedConditions.elementToBeClickable(By.id("finish"))).click();
  return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='complete-header']"))).getText();
 }
}
