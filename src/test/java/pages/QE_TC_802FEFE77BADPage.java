// QE-TC:QE-TC-802FEFE77BAD:v1
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;
import io.qameta.allure.Step;

public class QE_TC_802FEFE77BADPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String BASE_URL = System.getenv("QE_BASE_URL");
    private static final String USERNAME = System.getenv("QE_CRED_USERNAME");
    private static final String PASSWORD = System.getenv("QE_CRED_PASSWORD");

    public QE_TC_802FEFE77BADPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open base URL")
    public void openBaseUrl() {
        driver.get(BASE_URL);
    }

    @Step("Login if not already logged in")
    public void loginIfNecessary() {
        // Simple check: if login button is present, assume not logged in
        List<WebElement> loginButtons = driver.findElements(By.id("login-button"));
        if (!loginButtons.isEmpty()) {
            driver.findElement(By.id("user-name")).sendKeys(USERNAME);
            driver.findElement(By.id("password")).sendKeys(PASSWORD);
            driver.findElement(By.id("login-button")).click();
            // Wait for Products page to load
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_container")));
        }
    }

    @Step("Add product '{productName}' to cart")
    public void addProductToCart(String productName) {
        // Locate the product container by its name and click the corresponding "Add to cart" button
        String xpath = "//div[text()='" + productName + "']/ancestor::div[contains(@class,'inventory_item')]//button[contains(@class,'btn_inventory')]";
        WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        addButton.click();
        // Wait for the toast confirmation (if present)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
    }

    @Step("Get current cart count")
    public int getCartCount() {
        try {
            WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a.shopping_cart_link span.shopping_cart_badge")));
            return Integer.parseInt(badge.getText().trim());
        } catch (Exception e) {
            // If badge is not present, count is zero
            return 0;
        }
    }

    @Step("Navigate to Cart page")
    public void navigateToCart() {
        WebElement cartIcon = driver.findElement(By.cssSelector("a.shopping_cart_link"));
        cartIcon.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cart_contents_container")));
    }

    @Step("Verify product '{productName}' is present in cart")
    public boolean isProductInCart(String productName) {
        List<WebElement> items = driver.findElements(By.cssSelector("div.cart_item div.inventory_item_name"));
        for (WebElement item : items) {
            if (productName.equals(item.getText().trim())) {
                return true;
            }
        }
        return false;
    }
}
