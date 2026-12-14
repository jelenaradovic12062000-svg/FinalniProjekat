package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {
    private InventoryPage inventoryPage;

    private final By pageTitle = By.className("title");
    private final By sortDropdown = By.tagName("select");
    private final By productPrices = By.className("inventory_item_price");
    private final By productNames = By.className("inventory_item_name");
    private final By addBackpackBtn = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeBackpackBtn = By.id("remove-sauce-labs-backpack");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By burgerMenuBtn = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By resetAppStateLink = By.id("reset_sidebar_link");
    private final By closeMenuBtn = By.id("react-burger-cross-btn");

    public InventoryPage(WebDriver driver) {
   super(driver);
}

public String getPageTitle() {
        return getText(pageTitle);
}
public void selectSortOption(String visibleText) {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByVisibleText(visibleText);
}

public List<Double> getAllProductPrices() {
        List<WebElement>priceElements = driver.findElements(productPrices);
        List<Double>prices = new ArrayList<>();
        for (WebElement el : priceElements) {
            prices.add(Double.parseDouble(el.getText().replace("$","")));
        }
        return prices;
     }

     public List<String> getAllProductNames() {
        List<WebElement> nameElements = driver.findElements(productNames);
        List<String> names = new ArrayList<>();
        for (WebElement el : nameElements) {
            names.add(el.getText());
        }
        return names;
     }

     public void  addBackpackToCart() {
        click(addBackpackBtn);
     }
      public void RemoveBackpackFromCart() {
        click(removeBackpackBtn);
      }

      public String GetCartBadgeCount() {
        return getText(cartBadge);
      }

      public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
      }

      public void goToCart() {
        click(cartIcon);
      }

      public void logout() {
        click(burgerMenuBtn);
        click(logoutLink);
      }

      public void resetAppState() {
        click(burgerMenuBtn);
        click(resetAppStateLink);
        click(closeMenuBtn);
      }

      public String getBackpackButtonText() {
        By backpackBtn = By.xpath("//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button");
        return getText(backpackBtn);
          }

          public void removeBackpackFromCart(){
         click(removeBackpackBtn);
          }

          public String getCartBadgeCount(){
        return getText(cartBadge);
           }
         }