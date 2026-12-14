package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import javax.print.DocFlavor;

public class CartPage extends BasePage {
    private final By cartItemName = By.className("inventory_item_name");
    private final By removeBackpackBtn = By.id("remove-sauce-labs-backpack");
    private final By continueShoppingBtn = By.id("continue-shopping");
    private final By checkoutBtn = By.id("checkout");
    private final By getCartItems = By.className("cart_item");
    private final By cartQuantityBox = By.className("cart_quantity");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getCartItemName(){
        return getText(cartItemName);
    }

    public void removeBackpack(){
        click(removeBackpackBtn);
    }

    public void clickContinueShopping(){
        click(continueShoppingBtn);
    }

    public void clickCheckout(){
        click(checkoutBtn);
    }

    public int getNumberOfItemsInCart(){
        return driver.findElements(getCartItems).size();
    }

    public boolean isQuantityFieldEditable(){
        WebElement qtyElement = waitForVisibility(cartQuantityBox);
        return qtyElement.getTagName().equalsIgnoreCase("input");
        }
     }
