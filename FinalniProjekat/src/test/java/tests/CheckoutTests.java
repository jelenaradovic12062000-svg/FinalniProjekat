package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutTests extends BaseTest {
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutStepOnePage checkoutStepOnePage;

    @BeforeMethod
    public void setupCheckout(){
        loginPage.login("standard_user" , "secret_sauce");
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
        checkoutStepOnePage = new CheckoutStepOnePage(driver);
    }

    @Test(priority = 1, description = "TC_20: Checkout validation when First Name is empty")
     public void tc20_checkoutEmptyFirstName(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillInformation("" , "Moe" , "11000");
        Assert.assertEquals(checkoutStepOnePage.getErrorMessage(),"Error: First Name is required");
    }

    @Test(priority = 2, description = "TC_21: Checkout validation when Last Name is empty")
     public void tc21_checkoutEmptyLastName(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillInformation("Joe", "", "11000");
        Assert.assertEquals(checkoutStepOnePage.getErrorMessage(), "Error: Last Name is required");
    }

    @Test(priority = 3, description = "TC_22: Checkout validation when Zip/Postal Code is empty")
     public void tc22_checkoutEmptyZipCode(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillInformation("Joe" , "Moe" , "");
        Assert.assertEquals(checkoutStepOnePage.getErrorMessage(), "Error: Postal Code is required");
    }

    @Test(priority = 4, description = "TC_23: Verify order summary and complete purchase")
     public void tc23_completeOrder(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillInformation("Joe" ,"Moe" ,"11000");

        CheckoutStepTwoPage stepTwoPage = new CheckoutStepTwoPage(driver);
        Assert.assertTrue(stepTwoPage.getTotalPriceText().contains("$32.39"));

        stepTwoPage.clickFinish();
        CheckoutCompletePage completePage = new CheckoutCompletePage(driver);
        Assert.assertEquals(completePage.getCompleteHeaderText(), "Thank you for your order!");
    }

    @Test(priority = 5, description = "TC_25/ BUG-01: Attempt to checkout with an empty shopping cart")
    public void tc25_checkoutWithEmptyCart(){
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        Assert.assertFalse(driver.getCurrentUrl().contains("checkout-step-one.html"), "BUG-01: Application allows checkout with an empty cart!");
    }

    @Test(priority = 6, description = "TC_26/ BUG-02: Checkout validation when whitespace-only input is entered")
     public void tc26_checkoutWhitespaceInput(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillInformation("" , "" , "");
        Assert.assertFalse(driver.getCurrentUrl().contains("checkout-step-two.html"), "BUG-02: Application accepts whitespace-only strings!");
    }

    @Test(priority = 7, description = "TC_27/ BUG-03: Checkout validation when numbers and special characters are entered in Name")
    public void tc27_checkoutSpecialCharactersInName(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillInformation("1234!@#", "&7890$%", "11000" );
        Assert.assertFalse(driver.getCurrentUrl().contains("checkout-step-two.html"), "BUG-03: Application accepts numbers and special characters as names!");
     }

    @Test(priority = 8, description = "TC28/ BUG-04: Checkout validation when letters and special characters are entered in Zip Code")
     public void tc28_checkoutInvalidZipCode(){
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillInformation("Joe" , "Moe" , "ABC@#$");
        Assert.assertFalse(driver.getCurrentUrl().contains("checkout-step-two.html"), "BUG-04: Application accepts 'ABC@#$' as a valid postal code!");
        }
     }
