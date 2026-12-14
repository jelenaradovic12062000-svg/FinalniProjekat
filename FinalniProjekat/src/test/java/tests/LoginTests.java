package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;

public class LoginTests extends BaseTest {

    @Test(priority = 1, description = "TC_01-Successful login with valid credentials")
    public void testValidLogin() {
        loginPage.login("standard_user", "secret_sauce");
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
    }

    @Test(priority = 2, description = "TC_02-Unsuccessful login with locked_out_user")
    public void tc02_unsuccessfulLoginWithLockedOutUser() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(priority = 3, description = "TC_03-Login validation when Username field is left empty")
    public void tc03_loginValidationWhenUsernameIsEmpty() {
        loginPage.login("", "secret_sauce");
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
    }

    @Test(priority = 4, description = "TC_04- Login validation when Password field is left empty")
    public void tc04_loginValidationWhenPasswordIsEmpty() {
        loginPage.login("standard_user", "");
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");
    }

    @Test(priority = 5, description = "TC_05-Login validation when both Username and Password fields are empty")
    public void tc05_loginValidationWhenBothFieldsAreEmpty() {
        loginPage.login("", "");
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");
    }

    @Test(priority = 6, description = "TC_06-Unsuccessful login with non-existent username and wrong password")
    public void tc06_unsuccessfulLoginWithInvalidCredentials() {
        loginPage.login("invalid_user", "wrong_password");
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 7, description = "TC_24-Log out from the application via sidebar menu")
    public void tc24_logoutFromApplication() {
        loginPage.login("standard_user", "secret_sauce");
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.logout();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
      }
    }
