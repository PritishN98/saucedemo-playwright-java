package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class PurchaseFlowTest extends BaseTest {

    @Test
    public void completeCheckoutForTwoProducts() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.open(BASE_URL);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart("sauce-labs-backpack");
        inventoryPage.addItemToCart("sauce-labs-bike-light");
        Assert.assertEquals(inventoryPage.getCartCount(), "2");

        inventoryPage.openCart();
        CartPage cartPage = new CartPage(page);
        Assert.assertTrue(cartPage.hasItem("Sauce Labs Backpack"));
        Assert.assertTrue(cartPage.hasItem("Sauce Labs Bike Light"));
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(page);
        checkoutPage.enterShippingDetails("Pritish", "Nagargoje", "411001");
        checkoutPage.finishOrder();

        Assert.assertEquals(checkoutPage.getConfirmationHeader(), "Thank you for your order!");
    }
}
