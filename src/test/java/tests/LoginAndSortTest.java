package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginAndSortTest extends BaseTest {

    @Test
    public void lockedOutUserShowsErrorBanner() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.open(BASE_URL);
        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }

    @Test
    public void sortProductsLowToHighOrdersPricesAscending() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.open(BASE_URL);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(page);
        Assert.assertTrue(inventoryPage.isLoaded());
        inventoryPage.sortBy("lohi");

        List<Double> actualPrices = inventoryPage.getAllPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);
        Assert.assertEquals(actualPrices, expectedPrices);
    }
}
