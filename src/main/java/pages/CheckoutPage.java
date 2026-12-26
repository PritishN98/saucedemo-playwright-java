package pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {
    private final Page page;

    public CheckoutPage(Page page) {
        this.page = page;
    }

    public void enterShippingDetails(String firstName, String lastName, String postalCode) {
        page.locator("[data-test='firstName']").fill(firstName);
        page.locator("[data-test='lastName']").fill(lastName);
        page.locator("[data-test='postalCode']").fill(postalCode);
        page.locator("[data-test='continue']").click();
    }

    public void finishOrder() {
        page.locator("[data-test='finish']").click();
    }

    public String getConfirmationHeader() {
        return page.locator(".complete-header").textContent();
    }
}
