package pages;

import com.microsoft.playwright.Page;

public class CartPage {
    private final Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    public boolean hasItem(String itemName) {
        return page.locator(".inventory_item_name", new Page.LocatorOptions().setHasText(itemName)).isVisible();
    }

    public void proceedToCheckout() {
        page.locator("[data-test='checkout']").click();
    }
}
