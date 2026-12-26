package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage {
    private final Page page;
    private final Locator sortDropdown;
    private final Locator cartLink;
    private final Locator cartBadge;

    public InventoryPage(Page page) {
        this.page = page;
        this.sortDropdown = page.locator("[data-test='product-sort-container']");
        this.cartLink = page.locator(".shopping_cart_link");
        this.cartBadge = page.locator(".shopping_cart_badge");
    }

    public boolean isLoaded() {
        return page.url().contains("inventory.html");
    }

    public void sortBy(String optionValue) {
        sortDropdown.selectOption(optionValue);
    }

    public List<Double> getAllPrices() {
        return page.locator(".inventory_item_price").allTextContents().stream()
                .map(text -> Double.parseDouble(text.replace("$", "").trim()))
                .collect(Collectors.toList());
    }

    public void addItemToCart(String productSlug) {
        page.locator("[data-test='add-to-cart-" + productSlug + "']").click();
    }

    public String getCartCount() {
        return cartBadge.textContent();
    }

    public void openCart() {
        cartLink.click();
    }
}
