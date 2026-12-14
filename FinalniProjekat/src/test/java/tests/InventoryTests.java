package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTests extends BaseTest {
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void loginToApp(){
        loginPage.login("standard_user" , "secret_sauce");
        inventoryPage = new InventoryPage(driver) ;
    }

    @Test(priority = 1, description = "TC_07: Sort product by Price(low to high)")
    public void  tc07_sortByPriceLowToHigh(){
        inventoryPage.selectSortOption("Price (low to high)");
        List<Double> actualPrices = inventoryPage.getAllProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);
        Assert.assertEquals(actualPrices , expectedPrices);
    }

    @Test(priority = 2, description = "TC_08: Sort products by Price (high to low)")
    public void tc08_sortByPriceHighToLow(){
        inventoryPage.selectSortOption("Price (high to low)");
        List<Double> actualPrices = inventoryPage.getAllProductPrices();
         List<Double> expectedPrices = new ArrayList<>(actualPrices);
         expectedPrices.sort(Collections.reverseOrder());
         Assert.assertEquals(actualPrices , expectedPrices);
    }

    @Test(priority = 3, description = "TC_09: Sort product reverse alphabetical by Name(Z to A)")
    public void tc09_sortByNameZToA(){
        inventoryPage.selectSortOption("Name (Z to A)");
        List<String> actualNames = inventoryPage.getAllProductNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Collections.reverseOrder());
        Assert.assertEquals(actualNames , expectedNames);
    }

    @Test(priority = 4, description = "TC_10:Sort product by Name (A to Z)")
    public void tc10_sortByNameAToZ(){
        inventoryPage.selectSortOption("Name (Z to A)");
        inventoryPage.selectSortOption("Name (A to Z)");
        List<String> actualNames = inventoryPage.getAllProductNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);
        Assert.assertEquals(actualNames , expectedNames);
    }

    @Test(priority = 5, description = "TC_11: Open product details page by clicking product title")
    public void tc11_openProductDetails(){
        driver.findElement(By.id("item_4_title_link")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item.html"));
        Assert.assertEquals(driver.findElement(By.className("inventory_details_name")).getText(), "Sauce Labs Backpack");
    }

    @Test(priority = 6, description = "TC_12:Return to Products page from product details using Back to products")
    public void tc12_backToProductsFromDetails(){
        driver.findElement(By.id("item_4_title_link")).click();
        driver.findElement(By.id("back-to-products")).click();
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        }
     }
