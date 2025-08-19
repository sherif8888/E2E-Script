package Tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

      private WebDriver driver;
    private By backpackAddToCart = By.id("add-to-cart-sauce-labs-backpack");
    private By bikeLightAddToCart = By.id("add-to-cart-sauce-labs-bike-light");
    private By cartIcon = By.className("shopping_cart_link");

    public HomePage(WebDriver driver) {
        this.driver = driver;

    }
   public void addBackpackToCart() {
        driver.findElement(backpackAddToCart).click();
    }

    public void addBikeLightToCart() {
        driver.findElement(bikeLightAddToCart).click();
    }

    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }

}
