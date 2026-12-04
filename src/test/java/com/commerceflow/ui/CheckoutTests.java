package com.commerceflow.ui;
import com.commerceflow.config.Settings;
import com.commerceflow.pages.InventoryPage;
import com.commerceflow.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class CheckoutTests extends BaseUiTest {
 @Test(groups={"ui","regression"}) public void addItemToCartAndCheckout() {
  InventoryPage inventory=new LoginPage(driver).open().login(Settings.username(),Settings.password());
  Assert.assertTrue(inventory.loaded()); inventory.addBackpack();
  Assert.assertEquals(inventory.cartCount(),1);
  var cart=inventory.openCart();
  Assert.assertEquals(cart.firstItemName(),"Sauce Labs Backpack");
  Assert.assertEquals(cart.checkout().enterCustomer("Demo","Tester","12345").finishOrder(),"Thank you for your order!");
 }
}
