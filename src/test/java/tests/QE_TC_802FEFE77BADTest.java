// QE-TC:QE-TC-802FEFE77BAD:v1
package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import pages.QE_TC_802FEFE77BADPage;

public class QE_TC_802FEFE77BADTest {

    private WebDriver driver;
    private QE_TC_802FEFE77BADPage page;

    @BeforeEach
    public void setUp() {
        // Assuming chromedriver is available in system PATH
        driver = new ChromeDriver();
        page = new QE_TC_802FEFE77BADPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @Tag("smoke")
    @DisplayName("Add single product to cart and verify cart count")
    @Description("Validate that a logged‑in user can add one product to the cart and the cart count updates to 1.")
    public void testAddSingleProductToCart() {
        page.openBaseUrl();
        page.loginIfNecessary();
        page.addProductToCart("Sauce Labs Backpack");
        int cartCount = page.getCartCount();
        assertEquals(1, cartCount, "Cart count should be 1 after adding a product");
        page.navigateToCart();
        boolean productPresent = page.isProductInCart("Sauce Labs Backpack");
        assertEquals(true, productPresent, "Backpack product should be present in the cart");
    }
}
