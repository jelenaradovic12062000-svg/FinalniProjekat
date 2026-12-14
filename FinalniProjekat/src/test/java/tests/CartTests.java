package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;

public class CartTests extends  BaseTest {
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void loginToApp(){
        loginPage.login("standard_user" , "secret_sauce");
        inventoryPage = new InventoryPage(driver);
    }

    @Test(priority = 1, description = "TC_13: Add a single product to the shopping cart")
    public void tc13_addSingleProductToCart(){
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");
    }

    @Test(priority = 2, description = "TC_14: Add multiple products to the shopping cart")
    public void tc14_addMultipleProductsToCart(){
        inventoryPage.addBackpackToCart();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(),"2");
      }

      @Test(priority = 3, description = "TC_15: Remove a product from the cart directly on the Inventory page")
     public void tc15_removeProductOnInventoryPage(){
        inventoryPage.addBackpackToCart();
        inventoryPage.removeBackpackFromCart();
        Assert.assertFalse(inventoryPage.isCartBadgeDisplayed());
      }

      @Test(priority = 4, description = "TC_16: Navigate to Cart and veryfy added product details")
    public void tc16_verifyProductInCart(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getCartItemName(), "Sauce Labs Backpack");
      }

      @Test(priority = 5, description = "TC17: Remove a droduct from inside the Cart page")
    public void tc17_removeProductInsideCart(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.removeBackpack();
        Assert.assertEquals(cartPage.getNumberOfItemsInCart(), 0);
      }

      @Test(priority = 6, description = "TC_18: Return to Products page using Continue Shopping button")
     public void tc18_continueShoppingFromCart(){
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.clickContinueShopping();
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
      }

      @Test(priority = 7, description = "TC_19: Proceed to Checkout Step One from Cart page")
     public void tc19_proceedToCheckoutFromCart(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one.html"));
      }

      @Test(priority = 8, description = "TC_29/ BUG-05: Reset App State resets product button on Inventory page")
     public void tc29_resetAppStateOnInventoryPage(){
        inventoryPage.addBackpackToCart();
        inventoryPage.resetAppState();
        Assert.assertEquals(inventoryPage.getBackpackButtonText(), "Add to cart" , "BUG-05: Button remains stuck on 'Remove'!");
      }

      @Test(priority = 9, description = "TC_30/ BUG-06: Reset App State clears items on Cart page")
     public void tc30_resetAppStateOnCartPage(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        inventoryPage.resetAppState();
        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getNumberOfItemsInCart(), 0, "BUG-06: Item remains visually listed on /cart.html!");
      }

      @Test(priority = 10, description = "TC_31 / BUG-07: User can update product quantity on Cart page")
     public void tc31_updateQuantityOnCartPage(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isQuantityFieldEditable(), "BUG-07: QTY field is static text and cannot be edited!");
      }

      @Test(priority = 11, description = "TC_32 / BUG-08: Shopping cart isolation across different user accounts")
     public void tc32_cartIsolationAcrossAccounts(){
        inventoryPage.addBackpackToCart();
        inventoryPage.logout();
        loginPage.login("error_user" , "secret_sauce");
        Assert.assertFalse(inventoryPage.isCartBadgeDisplayed(), "BUG-08: Cart items persist across different user accounts!");
           }
         }
